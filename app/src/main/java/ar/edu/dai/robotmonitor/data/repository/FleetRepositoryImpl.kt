package ar.edu.dai.robotmonitor.data.repository

import ar.edu.dai.robotmonitor.data.local.RobotLocalDataSource
import ar.edu.dai.robotmonitor.data.toDomain
import ar.edu.dai.robotmonitor.data.toEntity
import ar.edu.dai.robotmonitor.domain.model.RefreshResult
import ar.edu.dai.robotmonitor.domain.model.Robot
import ar.edu.dai.robotmonitor.domain.repository.FleetRepository
import ar.edu.dai.robotmonitor.remote.RobotApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.coroutines.cancellation.CancellationException

class FleetRepositoryImpl(
    private val api: RobotApi,
    private val local: RobotLocalDataSource
) : FleetRepository {

    override val robots: Flow<List<Robot>> =
        local.observe().map { list -> list.map { it.toDomain() } }

    override suspend fun refresh(): RefreshResult = try {
        val remote = api.obtenerRobots()
        local.replaceFleet(remote.map { it.toEntity() })
        RefreshResult.Success
    } catch (e: CancellationException) {
        throw e                                   // nunca tragar la cancelación
    } catch (e: Exception) {
        RefreshResult.Failure(e.message)          // NO se toca Room: se conserva lo último válido
    }
}
