package ar.edu.dai.robotmonitor.domain.repository

import ar.edu.dai.robotmonitor.domain.model.OperatorResult

interface OperatorRepository {
    suspend fun fetchOperator(): OperatorResult
}
