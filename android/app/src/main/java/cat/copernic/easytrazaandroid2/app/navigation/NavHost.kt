package cat.copernic.easytrazaandroid2.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import cat.copernic.easytrazaandroid2.app.albaraproveidor.presentation.viewmodel.AlbaranViewModel
import cat.copernic.easytrazaandroid2.app.login.presentation.screen.LoginScreen
import cat.copernic.easytrazaandroid2.app.login.presentation.viewmodel.LoginViewModel
import cat.copernic.easytrazaandroid2.app.lot.presentation.viewmodel.LotViewModel
import cat.copernic.easytrazaandroid2.app.settings.presentation.screen.SettingsScreen
import cat.copernic.easytrazaandroid2.app.settings.presentation.viewmodel.SettingsViewModel
import cat.copernic.easytrazaandroid2.app.data.remote.SessionManager

@Composable
fun AppNavHost(
    loginViewModel: LoginViewModel,
    settingsViewModel: SettingsViewModel,
    lotViewModel: LotViewModel,
    albaranViewModel: AlbaranViewModel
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
                    navController.navigate("main") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onOpenIpSettings = {
                    navController.navigate("settings_ip")
                }
            )
        }

        // ================= MAIN (BOTTOM NAV APP) =================
        composable("main") {
            MainScreen(
                lotViewModel = lotViewModel,
                albaranViewModel = albaranViewModel,
                onLogout = {

                    SessionManager.token = null

                    navController.navigate("login") {
                        popUpTo(0)
                    }
                }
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