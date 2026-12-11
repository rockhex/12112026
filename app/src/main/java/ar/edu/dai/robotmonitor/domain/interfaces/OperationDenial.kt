package ar.edu.dai.robotmonitor.domain.interfaces

import ar.edu.dai.robotmonitor.domain.model.Robot
import ar.edu.dai.robotmonitor.domain.model.RobotStatus

sealed interface OperationDenial {
    data object InProgress : OperationDenial
    data class NotIdle(val status: RobotStatus) : OperationDenial
    data object LowBattery : OperationDenial
    data object StaleTelemetry : OperationDenial
}

