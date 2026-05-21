package cat.copernic.easytrazaandroid2.app.navigation


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Bg = Color(0xFF1A0F0A)
private val Gold = Color(0xFFFFD000)

enum class BottomScreen {
    LOTS,
    CREATE_ALBARA
}

@Composable
fun BottomNavBar(
    current: BottomScreen,
    onLotsClick: () -> Unit,
    onCreateClick: () -> Unit,
    onLogoutClick: () -> Unit
) {

    NavigationBar(
        containerColor = Bg
    ) {

        NavigationBarItem(
            selected = current == BottomScreen.LOTS,
            onClick = onLotsClick,
            icon = {
                Icon(
                    Icons.Default.List,
                    contentDescription = "Lots"
                )
            },
            label = {
                Text("Lots")
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Gold,
                selectedTextColor = Gold,
                indicatorColor = Color.Black,
                unselectedIconColor = Color.White,
                unselectedTextColor = Color.White
            )
        )

        NavigationBarItem(
            selected = current == BottomScreen.CREATE_ALBARA,
            onClick = onCreateClick,
            icon = {
                Icon(
                    Icons.Default.Add,
                    contentDescription = "Crear albarán"
                )
            },
            label = {
                Text("Albarán")
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Gold,
                selectedTextColor = Gold,
                indicatorColor = Color.Black,
                unselectedIconColor = Color.White,
                unselectedTextColor = Color.White
            )
        )

        NavigationBarItem(
            selected = false,
            onClick = onLogoutClick,
            icon = {
                Icon(
                    Icons.Default.ExitToApp,
                    contentDescription = "Logout"
                )
            },
            label = {
                Text("Logout")
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Gold,
                selectedTextColor = Gold,
                indicatorColor = Color.Black,
                unselectedIconColor = Color.White,
                unselectedTextColor = Color.White
            )
        )
    }
}