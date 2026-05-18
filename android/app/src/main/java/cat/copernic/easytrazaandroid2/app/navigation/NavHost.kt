package cat.copernic.easytrazaandroid2.app.navigation


import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import cat.copernic.easytrazaandroid2.app.login.presentation.screen.LoginScreen
import cat.copernic.easytrazaandroid2.app.settings.presentation.screen.HomeScreen
import cat.copernic.easytrazaandroid2.app.login.presentation.viewmodel.LoginViewModel
import cat.copernic.easytrazaandroid2.app.settings.presentation.screen.SettingsScreen
import cat.copernic.easytrazaandroid2.app.settings.presentation.viewmodel.SettingsViewModel

@Composable
fun AppNavHost(
    loginViewModel: LoginViewModel,
    settingsViewModel: SettingsViewModel
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(
                viewModel = loginViewModel,
                onLogged = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onOpenIpSettings = {
                    navController.navigate("settings_ip")
                }
            )
        }

        composable("home") {
            HomeScreen()
        }

        composable("settings_ip") {
            SettingsScreen(
                viewModel = settingsViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}