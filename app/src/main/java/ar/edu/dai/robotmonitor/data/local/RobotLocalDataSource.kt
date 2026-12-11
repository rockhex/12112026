package ar.edu.dai.robotmonitor.data.local

import androidx.room.withTransaction
import kotlinx.coroutines.flow.Flow

class RobotLocalDataSource(private val db: RobotDatabase) {
    private val dao = db.robotDao()

    fun observe(): Flow<List<RobotEntity>> = dao.observarTodos()

    /** Reemplazo atómico: o se aplica completo o no se aplica. Lista vacía válida = flota vacía. */
    suspend fun replaceFleet(robots: List<RobotEntity>) = db.withTransaction {
        dao.eliminarTodos()
        dao.insertarTodos(robots)
    }
}
