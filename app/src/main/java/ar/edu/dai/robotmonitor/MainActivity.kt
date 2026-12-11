package ar.edu.dai.robotmonitor

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import ar.edu.dai.robotmonitor.data.local.RobotDatabase
import ar.edu.dai.robotmonitor.data.local.RobotLocalDataSource
import ar.edu.dai.robotmonitor.data.repository.FleetRepositoryImpl
import ar.edu.dai.robotmonitor.data.repository.OperationRepositoryImpl
import ar.edu.dai.robotmonitor.data.repository.OperatorRepositoryImpl
import ar.edu.dai.robotmonitor.domain.SystemTimeClock
import ar.edu.dai.robotmonitor.mock.MockSettings
import ar.edu.dai.robotmonitor.remote.ApiClient
import ar.edu.dai.robotmonitor.ui.RobotRoute
import ar.edu.dai.robotmonitor.ui.RobotViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: RobotViewModel by viewModels { robotViewModelFactory(applicationContext) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF174C72))) {
                RobotRoute(viewModel)
            }
        }
    }
}

private fun robotViewModelFactory(context: Context): ViewModelProvider.Factory = viewModelFactory {
    initializer {
        val client = ApiClient(MockSettings(context))
        val local = RobotLocalDataSource(RobotDatabase.get(context))
        RobotViewModel(
            fleet = FleetRepositoryImpl(client.api, local),
            operations = OperationRepositoryImpl(client.api),
            operators = OperatorRepositoryImpl(client),
            clock = SystemTimeClock
        )
    }
}