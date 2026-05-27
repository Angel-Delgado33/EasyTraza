package cat.copernic.easytrazaandroid2.app.navigation


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import cat.copernic.easytrazaandroid2.app.albaraproveidor.presentation.screen.AlbaranRecepcionScreen
import cat.copernic.easytrazaandroid2.app.albaraproveidor.presentation.viewmodel.AlbaranViewModel
import cat.copernic.easytrazaandroid2.app.lot.presentation.screen.LotScreen
import cat.copernic.easytrazaandroid2.app.lot.presentation.viewmodel.LotViewModel

private val Bg = Color(0xFF120B08)

@Composable
fun MainScreen(
    lotViewModel: LotViewModel,
    albaranViewModel: AlbaranViewModel,
    onLogout: () -> Unit
){

    var currentScreen by remember {
        mutableStateOf(BottomScreen.LOTS)
    }
    LaunchedEffect(currentScreen) {
        if (currentScreen == BottomScreen.CREATE_ALBARA) {
            albaranViewModel.init()
        }
    }

    Scaffold(
        containerColor = Bg,

        bottomBar = {

            BottomNavBar(
                current = currentScreen,

                onLotsClick = {
                    currentScreen = BottomScreen.LOTS
                },

                onCreateClick = {
                    currentScreen = BottomScreen.CREATE_ALBARA
                },

                onLogoutClick = {
                    onLogout()
                }
            )
        }
    ) { padding ->

        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .padding(padding)
                .background(Bg)
        ) {

            when (currentScreen) {

                BottomScreen.LOTS -> {
                    LotScreen(lotViewModel)
                }

                BottomScreen.CREATE_ALBARA -> {
                    AlbaranRecepcionScreen(albaranViewModel)
                }
            }
        }
    }
}