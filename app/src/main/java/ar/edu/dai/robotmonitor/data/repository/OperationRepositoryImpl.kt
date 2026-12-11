package ar.edu.dai.robotmonitor.data.repository

import ar.edu.dai.robotmonitor.domain.model.OperationOutcome
import ar.edu.dai.robotmonitor.domain.repository.OperationRepository
import ar.edu.dai.robotmonitor.remote.RobotApi
import kotlin.coroutines.cancellation.CancellationException

class OperationRepositoryImpl(private val api: RobotApi) : OperationRepository {

    override suspend fun request(robotId: String): OperationOutcome = try {
        val reply = api.solicitarOperacion(robotId)
        if (reply.accepted) OperationOutcome.Accepted(reply.detail)
        else OperationOutcome.Rejected(reply.detail)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        OperationOutcome.Unknown(e.message)      // timeout o falla: NO es un rechazo
    }
}
