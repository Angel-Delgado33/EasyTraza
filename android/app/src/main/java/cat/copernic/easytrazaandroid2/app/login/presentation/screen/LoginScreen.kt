package cat.copernic.easytrazaandroid2.app.login.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import cat.copernic.easytrazaandroid2.R
import cat.copernic.easytrazaandroid2.app.login.domain.model.User
import cat.copernic.easytrazaandroid2.app.login.presentation.viewmodel.LoginViewModel

@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    onLogged: (String) -> Unit,
    onOpenIpSettings: () -> Unit
) {

    val state by viewModel.state.collectAsState()

    println("🔵 LoginScreen RECOMPOSE")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    listOf(
                        Color(0xFF1A0F0A),
                        Color(0xFF3B1F0F),
                        Color(0xFFFF8C00),
                        Color(0xFFFFD000)
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(Modifier.height(40.dp))

            Text(stringResource(R.string.qui_n_eres), color = Color.White)

            Text(stringResource(R.string.servidor, state.currentIp), color = Color.White)

            Spacer(Modifier.height(16.dp))

            if (state.loading) {
                CircularProgressIndicator(color = Color.White)
            }

            state.error?.let {
                Text(it, color = Color.Red)
            }

            if (state.users.isNotEmpty()) {

                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    items(state.users) { user ->
                        ProfileCard(user) {
                            viewModel.login(user.email) { token ->
                                onLogged(token)
                            }
                        }
                    }
                }
            }
        }

        // 🔥 BOTÓN IP (SOLO NAVEGACIÓN)
        Button(
            onClick = {
                println("🟣 NAVIGATE TO SETTINGS IP")
                onOpenIpSettings()
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Text(stringResource(R.string.cambiar_ip))
        }
    }
}
@Composable
fun ProfileCard(
    user: User,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .clickable { onClick() }
            .padding(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E1E1E)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {

            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(
                        Color(0xFFFFC107),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = user.name.first().uppercase(),
                    color = Color.Black
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = user.name,
                color = Color.White
            )
        }
    }
}