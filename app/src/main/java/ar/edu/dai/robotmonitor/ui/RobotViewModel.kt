package ar.edu.dai.robotmonitor.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ar.edu.dai.robotmonitor.domain.Clock
import ar.edu.dai.robotmonitor.domain.model.*
import ar.edu.dai.robotmonitor.domain.policy.OperationPolicy
import ar.edu.dai.robotmonitor.domain.repository.*
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class RobotViewModel(
    private val fleet: FleetRepository,
    private val operations: OperationRepository,
    private val operators: OperatorRepository,
    private val clock: Clock
) : ViewModel() {

    private data class Snapshot(
        val robots: List<Robot>?, val filter: RobotFilter, val query: String,
        val sync: SyncState, val requests: Map<String, RequestState>
    )

    private val filter = MutableStateFlow(RobotFilter.ALL)
    private val query = MutableStateFlow("")
    private val sync = MutableStateFlow(SyncState())
    private val requests = MutableStateFlow<Map<String, RequestState>>(emptyMap())

    // null = Room todavía no emitió; se distingue de "tabla vacía".
    private val robots: StateFlow<List<Robot>?> =
        fleet.robots.stateIn(viewModelScope, SharingStarted.Eagerly, null)

    // Reloj para que la antigüedad y la validación se re-evalúen sin recomponer a mano.
    private val ticker: Flow<Long> = flow { while (true) { emit(clock.nowMs()); delay(1_000) } }

    val uiState: StateFlow<RobotUiState> =
        combine(robots, filter, query, sync, requests) { r, f, q, s, req -> Snapshot(r, f, q, s, req) }
            .combine(ticker) { snapshot, now -> buildState(snapshot, now) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), RobotUiState())

    private val _operatorState = MutableStateFlow<OperatorUiState>(OperatorUiState.Idle)
    val operatorState: StateFlow<OperatorUiState> = _operatorState.asStateFlow()

    private var refreshJob: Job? = null
    private var operatorJob: Job? = null

    init { refresh() }    // ⚠ debe ir DESPUÉS de declarar las propiedades que usa

    // ---------- acciones de la UI ----------
    fun onRefresh() = refresh()
    fun onFilterChange(value: RobotFilter) { filter.value = value }
    fun onQueryChange(value: String) { query.value = value }

    fun onRequestOperation(robotId: String) {
        val robot = robots.value?.firstOrNull { it.id == robotId } ?: return   // dato actual, no el de la UI
        val inProgress = requests.value[robotId] is RequestState.InProgress
        val denial = OperationPolicy.check(robot, clock.nowMs(), inProgress)
        if (denial != null) return                       // validación fuera del botón

        requests.update { it + (robotId to RequestState.InProgress) }   // sin suspender entre check y set
        viewModelScope.launch {
            val state = when (val outcome = operations.request(robotId)) {
                is OperationOutcome.Accepted -> RequestState.Accepted(outcome.detail)
                is OperationOutcome.Rejected -> RequestState.Rejected(outcome.detail)
                is OperationOutcome.Unknown -> RequestState.Unknown(outcome.reason)
            }
            requests.update { it + (robotId to state) }
        }
    }

    fun onQueryOperator() {
        if (operatorJob?.isActive == true) return
        operatorJob = viewModelScope.launch {
            _operatorState.value = OperatorUiState.Loading
            _operatorState.value = when (val result = operators.fetchOperator()) {
                is OperatorResult.Success -> OperatorUiState.Success(result.info)
                is OperatorResult.Failure -> OperatorUiState.Error
            }
        }
    }

    // ---------- internos ----------
    private fun refresh() {
        if (refreshJob?.isActive == true) return          // guardia fuera del botón
        refreshJob = viewModelScope.launch {
            sync.update { it.copy(refreshing = true) }
            sync.value = when (val result = fleet.refresh()) {
                RefreshResult.Success -> SyncState(refreshing = false, last = LastSync.SUCCESS)
                is RefreshResult.Failure -> SyncState(false, LastSync.FAILURE, result.reason)
            }
        }
    }

    private fun buildState(s: Snapshot, now: Long): RobotUiState {
        val all = s.robots ?: return RobotUiState(filter = s.filter, query = s.query, refreshing = s.sync.refreshing)
        val items = all.applyFilter(s.filter, s.query).map { robot ->
            val request = s.requests[robot.id]
            RobotItemUi(
                robot = robot,
                ageSeconds = ((now - robot.updatedAt) / 1000L).coerceAtLeast(0),
                denial = OperationPolicy.check(robot, now, request is RequestState.InProgress),
                request = request
            )
        }
        return RobotUiState(
            fleetStatus = fleetStatusOf(all.isNotEmpty(), s.sync.last),
            items = items, filter = s.filter, query = s.query,
            refreshing = s.sync.refreshing, errorDetail = s.sync.error
        )
    }
}