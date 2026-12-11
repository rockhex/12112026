package ar.edu.dai.robotmonitor.ui

import ar.edu.dai.robotmonitor.domain.model.OperatorInfo
import ar.edu.dai.robotmonitor.domain.model.Robot
import ar.edu.dai.robotmonitor.domain.policy.OperationDenial

enum class RobotFilter { ALL, CRITICAL }

/** Los 4 estados que exige la consigna (+ contenido normal). */
enum class FleetStatus { INITIAL_LOADING, EMPTY_CONFIRMED, ERROR_NO_DATA, ERROR_WITH_DATA, CONTENT }

enum class LastSync { NONE, SUCCESS, FAILURE }
data class SyncState(
    val refreshing: Boolean = false,
    val last: LastSync = LastSync.NONE,
    val error: String? = null
)

sealed interface RequestState {
    data object InProgress : RequestState
    data class Accepted(val detail: String) : RequestState
    data class Rejected(val detail: String) : RequestState
    data class Unknown(val reason: String?) : RequestState
}

data class RobotItemUi(
    val robot: Robot,
    val ageSeconds: Long,
    val denial: OperationDenial?,        // null = se puede solicitar
    val request: RequestState?
) { val canRequest: Boolean get() = denial == null }

data class RobotUiState(
    val fleetStatus: FleetStatus = FleetStatus.INITIAL_LOADING,
    val items: List<RobotItemUi> = emptyList(),
    val filter: RobotFilter = RobotFilter.ALL,
    val query: String = "",
    val refreshing: Boolean = false,
    val errorDetail: String? = null
)

sealed interface OperatorUiState {
    data object Idle : OperatorUiState
    data object Loading : OperatorUiState
    data class Success(val info: OperatorInfo) : OperatorUiState
    data object Error : OperatorUiState
}

// ---- funciones puras (testeables sin Android) ----

internal fun fleetStatusOf(hasRobots: Boolean, last: LastSync): FleetStatus = when {
    hasRobots -> if (last == LastSync.FAILURE) FleetStatus.ERROR_WITH_DATA else FleetStatus.CONTENT
    else -> when (last) {
        LastSync.NONE -> FleetStatus.INITIAL_LOADING
        LastSync.SUCCESS -> FleetStatus.EMPTY_CONFIRMED
        LastSync.FAILURE -> FleetStatus.ERROR_NO_DATA
    }
}

internal fun List<Robot>.applyFilter(mode: RobotFilter, query: String): List<Robot> = filter { robot ->
    (mode == RobotFilter.ALL || robot.isCritical) &&
            (robot.name.contains(query, ignoreCase = true) || robot.id.contains(query, ignoreCase = true))
}