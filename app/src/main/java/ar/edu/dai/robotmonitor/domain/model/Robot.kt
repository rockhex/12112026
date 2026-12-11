package ar.edu.dai.robotmonitor.domain.model

data class Robot(
    val id: String,
    val name: String,
    val sector: String,
    val battery: Int,
    val status: RobotStatus,
    val updatedAt: Long
) {
    val isCritical: Boolean
        get() = status == RobotStatus.ERROR || battery < CRITICAL_BATTERY_BELOW

    companion object { const val CRITICAL_BATTERY_BELOW = 20 }   // estricto: < 20
}