package ar.edu.dai.robotmonitor.domain.policy

import ar.edu.dai.robotmonitor.domain.model.Robot
import ar.edu.dai.robotmonitor.domain.model.RobotStatus

object OperationPolicy {
    const val MIN_BATTERY_TO_OPERATE = 20      // >= 20
    const val MAX_TELEMETRY_AGE_MS = 30_000L   // <= 30 s

    /** null = permitido. Devuelve el primer motivo que falla, en este orden de prioridad. */
    fun check(robot: Robot, nowMs: Long, requestInProgress: Boolean): OperationDenial? = when {
        requestInProgress -> OperationDenial.InProgress
        robot.status != RobotStatus.IDLE -> OperationDenial.NotIdle(robot.status)
        robot.battery < MIN_BATTERY_TO_OPERATE -> OperationDenial.LowBattery
        nowMs - robot.updatedAt > MAX_TELEMETRY_AGE_MS -> OperationDenial.StaleTelemetry
        else -> null
    }
}
