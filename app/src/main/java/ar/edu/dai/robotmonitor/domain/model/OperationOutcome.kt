package ar.edu.dai.robotmonitor.domain.model

sealed interface OperationOutcome {
    data class Accepted(val detail: String) : OperationOutcome   // aceptación ≠ ejecución
    data class Rejected(val detail: String) : OperationOutcome   // rechazo explícito (accepted=false)
    data class Unknown(val reason: String?) : OperationOutcome   // sin respuesta: resultado incierto
}
// try { reply.accepted → Accepted/Rejected } catch(Cancellation) rethrow catch(Exception) → Unknown