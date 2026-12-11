package ar.edu.dai.robotmonitor.domain.model

sealed interface RefreshResult {
    data object Success : RefreshResult
    data class Failure(val reason: String?) : RefreshResult
}


enum class OperatorOrigin { PUBLIC_HTTPS, LOCAL_MOCK }


sealed interface OperatorResult {
    data class Success(val info: OperatorInfo) : OperatorResult
    data class Failure(val reason: String?) : OperatorResult
}
