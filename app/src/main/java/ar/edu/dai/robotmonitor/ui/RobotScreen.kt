package ar.edu.dai.robotmonitor.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ar.edu.dai.robotmonitor.R
import ar.edu.dai.robotmonitor.domain.model.OperatorOrigin

@Composable
fun RobotRoute(viewModel: RobotViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val operator by viewModel.operatorState.collectAsStateWithLifecycle()
    RobotScreen(
        state = state, operator = operator,
        onRefresh = viewModel::onRefresh,
        onFilterChange = viewModel::onFilterChange,
        onQueryChange = viewModel::onQueryChange,
        onRequest = viewModel::onRequestOperation,
        onQueryOperator = viewModel::onQueryOperator
    )
}

@Composable
fun RobotScreen(
    state: RobotUiState,
    operator: OperatorUiState,
    onRefresh: () -> Unit,
    onFilterChange: (RobotFilter) -> Unit,
    onQueryChange: (String) -> Unit,
    onRequest: (String) -> Unit,
    onQueryOperator: () -> Unit
) {
    Scaffold { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Text(stringResource(R.string.app_name), style = MaterialTheme.typography.headlineSmall)
                Text(stringResource(R.string.subtitle), style = MaterialTheme.typography.labelMedium)
            }
            item { OperatorCard(operator, onQueryOperator) }
            item {
                OutlinedTextField(
                    value = state.query, onValueChange = onQueryChange,
                    label = { Text(stringResource(R.string.search_label)) },
                    singleLine = true, modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = state.filter == RobotFilter.ALL,
                        onClick = { onFilterChange(RobotFilter.ALL) },
                        label = { Text(stringResource(R.string.filter_all)) }
                    )
                    FilterChip(
                        selected = state.filter == RobotFilter.CRITICAL,
                        onClick = { onFilterChange(RobotFilter.CRITICAL) },
                        label = { Text(stringResource(R.string.filter_critical)) }
                    )
                }
            }
            item {
                Button(onClick = onRefresh, enabled = !state.refreshing, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(R.string.refresh))
                }
                if (state.refreshing) LinearProgressIndicator(Modifier.fillMaxWidth())
                FleetBanner(state)
            }
            item {
                Text(stringResource(R.string.robots_count, state.items.size),
                    style = MaterialTheme.typography.titleMedium)
            }
            items(state.items, key = { it.robot.id }) { robotUi ->
                RobotCard(robotUi, onRequest = { onRequest(robotUi.robot.id) })
            }
        }
    }
}

@Composable
private fun FleetBanner(state: RobotUiState) {
    val text: String? = when (state.fleetStatus) {
        FleetStatus.INITIAL_LOADING -> stringResource(R.string.fleet_initial_loading)
        FleetStatus.EMPTY_CONFIRMED -> stringResource(R.string.fleet_empty)
        FleetStatus.ERROR_NO_DATA -> stringResource(R.string.fleet_error_no_data)
        FleetStatus.ERROR_WITH_DATA -> stringResource(R.string.fleet_error_with_data)
        FleetStatus.CONTENT -> if (state.items.isEmpty()) stringResource(R.string.fleet_no_match) else null
    }
    if (text != null) Text(text, style = MaterialTheme.typography.bodyMedium)
    if (state.fleetStatus == FleetStatus.ERROR_NO_DATA || state.fleetStatus == FleetStatus.ERROR_WITH_DATA) {
        state.errorDetail?.let { Text(it, style = MaterialTheme.typography.bodySmall) }
    }
}

@Composable
private fun OperatorCard(operator: OperatorUiState, onQuery: () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(stringResource(R.string.operator_title), style = MaterialTheme.typography.titleSmall)
            OutlinedButton(onClick = onQuery, enabled = operator !is OperatorUiState.Loading) {
                Text(stringResource(R.string.operator_query))
            }
            if (operator is OperatorUiState.Loading) LinearProgressIndicator(Modifier.fillMaxWidth())
            val text = when (operator) {
                OperatorUiState.Idle -> stringResource(R.string.operator_idle)
                OperatorUiState.Loading -> stringResource(R.string.operator_loading)
                OperatorUiState.Error -> stringResource(R.string.operator_error)
                is OperatorUiState.Success -> stringResource(
                    R.string.operator_result,
                    stringResource(
                        if (operator.info.origin == OperatorOrigin.PUBLIC_HTTPS) R.string.origin_public
                        else R.string.origin_mock
                    ),
                    operator.info.name, operator.info.username
                )
            }
            Text(text, style = MaterialTheme.typography.bodySmall)
        }
    }
}
