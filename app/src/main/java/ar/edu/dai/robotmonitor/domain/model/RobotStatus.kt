package ar.edu.dai.robotmonitor.domain.model

enum class RobotStatus {
    IDLE, WORKING, ERROR, UNKNOWN;

    companion object {
        fun fromRaw(raw: String?): RobotStatus = entries.firstOrNull { it.name == raw } ?: UNKNOWN
    }
}

