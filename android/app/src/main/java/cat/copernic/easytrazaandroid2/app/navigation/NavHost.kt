package cat.copernic.easytrazaandroid2.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import cat.copernic.easytrazaandroid2.app.login.presentation.screen.LoginScreen
import cat.copernic.easytrazaandroid2.app.login.presentation.viewmodel.LoginViewModel
import cat.copernic.easytrazaandroid2.app.lot.presentation.screen.LotScreen
import cat.copernic.easytrazaandroid2.app.lot.presentation.viewmodel.LotViewModel
import cat.copernic.easytrazaandroid2.app.settings.presentation.screen.SettingsScreen
import cat.copernic.easytrazaandroid2.app.settings.presentation.viewmodel.SettingsViewModel


@Composable
fun AppNavHost(
    loginViewModel: LoginViewModel,
    settingsViewModel: SettingsViewModel,
    lotViewModel: LotViewModel
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        // ================= LOGIN =================
        composable("login") {
            LoginScreen(
                viewModel = loginViewModel,
                onLogged = {
                    navController.navigate("lots") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onOpenIpSettings = {
                    navController.navigate("settings_ip")
                }
            )
        }

        // ================= LOTS (PANTALLA PRINCIPAL) =================
        composable("lots") {
            LotScreen(
                viewModel = lotViewModel
            )
        }

        // ================= SETTINGS =================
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