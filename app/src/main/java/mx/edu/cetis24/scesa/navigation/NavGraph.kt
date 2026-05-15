// app/src/main/java/mx/edu/cetis24/scesa/navigation/NavGraph.kt
package mx.edu.cetis24.scesa.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.lifecycle.viewmodel.compose.viewModel
import mx.edu.cetis24.scesa.ui.viewmodel.AsistenciaViewModel

import mx.edu.cetis24.scesa.ui.screens.HomeScreen
import mx.edu.cetis24.scesa.ui.screens.LoginScreen
import mx.edu.cetis24.scesa.ui.screens.RegistroManualScreen
import mx.edu.cetis24.scesa.ui.screens.ScannerScreen

sealed class Screen(val route: String) {
    object Login          : Screen("login")
    object Home           : Screen("home")
    object Scanner        : Screen("scanner")
    object RegistroManual : Screen("registro_manual")
}

@Composable
fun NavGraph(navController: NavHostController) {
    val asistenciaViewModel: AsistenciaViewModel = viewModel()
    NavHost(
        navController    = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onEscanearQR      = { navController.navigate(Screen.Scanner.route) },
                onRegistroManual  = { navController.navigate(Screen.RegistroManual.route) },
                onCerrarSesion    = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Scanner.route) {
            ScannerScreen(
                viewModel = asistenciaViewModel,
                onVolver = { navController.popBackStack() }
            )
        }

        composable(Screen.RegistroManual.route) {
            RegistroManualScreen(
                viewModel = asistenciaViewModel,
                onVolver = { navController.popBackStack() }
            )
        }
    }
}
