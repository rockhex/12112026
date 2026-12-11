package ar.edu.dai.robotmonitor.domain.repository

import ar.edu.dai.robotmonitor.domain.model.OperationOutcome

interface OperationRepository {
    suspend fun request(robotId: String): OperationOutcome
}
