package ar.edu.dai.robotmonitor.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ar.edu.dai.robotmonitor.R
import ar.edu.dai.robotmonitor.domain.policy.OperationDenial

@Composable
fun RobotCard(item: RobotItemUi, onRequest: () -> Unit) {
    val robot = item.robot
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text("${robot.id} · ${robot.name}", style = MaterialTheme.typography.titleMedium)
            Text(stringResource(R.string.sector, robot.sector))
            Text(stringResource(R.string.battery_status, robot.battery, robot.status.name))
            LinearProgressIndicator(
                progress = (robot.battery / 100f).coerceIn(0f, 1f),
                modifier = Modifier.fillMaxWidth()
            )
            Text(stringResource(R.string.telemetry_age, item.ageSeconds), style = MaterialTheme.typography.bodySmall)
            Button(onClick = onRequest, enabled = item.canRequest, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.request_operation))
            }
            item.denial?.takeIf { it != OperationDenial.InProgress }?.let {
                Text(it.label(), color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }
            item.request?.let { Text(it.label(), style = MaterialTheme.typography.bodyMedium) }
        }
    }
}

@Composable
private fun OperationDenial.label(): String = when (this) {
    OperationDenial.InProgress -> stringResource(R.string.request_in_progress)
    is OperationDenial.NotIdle -> stringResource(R.string.denial_not_idle, status.name)
    OperationDenial.LowBattery -> stringResource(R.string.denial_low_battery)
    OperationDenial.StaleTelemetry -> stringResource(R.string.denial_stale)
}

@Composable
private fun RequestState.label(): String = when (this) {
    RequestState.InProgress -> stringResource(R.string.request_in_progress)
    is RequestState.Accepted -> stringResource(R.string.request_accepted, detail)
    is RequestState.Rejected -> stringResource(R.string.request_rejected, detail)
    is RequestState.Unknown -> stringResource(R.string.request_unknown)
}
