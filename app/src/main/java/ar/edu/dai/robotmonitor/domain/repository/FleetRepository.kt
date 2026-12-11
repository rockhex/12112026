package ar.edu.dai.robotmonitor.domain.repository

import ar.edu.dai.robotmonitor.domain.model.RefreshResult
import ar.edu.dai.robotmonitor.domain.model.Robot
import kotlinx.coroutines.flow.Flow

interface FleetRepository {
    val robots: Flow<List<Robot>>          // fuente local observable (Room)
    suspend fun refresh(): RefreshResult
}
