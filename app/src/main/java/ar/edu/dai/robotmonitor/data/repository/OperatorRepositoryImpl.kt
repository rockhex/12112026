package ar.edu.dai.robotmonitor.data.repository

import ar.edu.dai.robotmonitor.domain.model.OperatorInfo
import ar.edu.dai.robotmonitor.domain.model.OperatorOrigin
import ar.edu.dai.robotmonitor.domain.model.OperatorResult
import ar.edu.dai.robotmonitor.domain.repository.OperatorRepository
import ar.edu.dai.robotmonitor.mock.OperatorSource
import ar.edu.dai.robotmonitor.remote.ApiClient
import kotlin.coroutines.cancellation.CancellationException

class OperatorRepositoryImpl(private val client: ApiClient) : OperatorRepository {

    override suspend fun fetchOperator(): OperatorResult = try {
        val public = client.operatorSource() == OperatorSource.PUBLIC
        val api = if (public) client.publicOperator else client.mockOperator
        val dto = api.consultarOperador()
        val origin = if (public) OperatorOrigin.PUBLIC_HTTPS else OperatorOrigin.LOCAL_MOCK
        OperatorResult.Success(OperatorInfo(dto.name, dto.username, origin))
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        OperatorResult.Failure(e.message)
    }
}
