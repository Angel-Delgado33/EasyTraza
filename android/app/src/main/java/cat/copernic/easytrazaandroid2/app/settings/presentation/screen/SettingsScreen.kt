package cat.copernic.easytrazaandroid2.app.settings.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cat.copernic.easytrazaandroid2.app.settings.presentation.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    onBack: () -> Unit
) {

    val ip by viewModel.ip.collectAsState()

    var showError by remember { mutableStateOf(false) }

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

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .align(Alignment.Center),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1E1E1E)
            )
        ) {

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Text(
                    text = "Configuración",
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = "Introduce la IP y puerto del backend",
                    color = Color.LightGray,
                    style = MaterialTheme.typography.bodyMedium
                )

                OutlinedTextField(
                    value = ip,
                    onValueChange = {
                        showError = false
                        viewModel.updateIp(it)
                    },
                    label = {
                        Text("Ej: 10.0.2.2:8080")
                    },
                    singleLine = true,
                    isError = showError,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        errorTextColor = Color.White,   // 🔥 FIX IMPORTANTE
                        cursorColor = Color(0xFFFFC107),
                        focusedBorderColor = Color(0xFFFFC107),
                        unfocusedBorderColor = Color.Gray,
                        errorBorderColor = Color.Red,
                        errorCursorColor = Color.Red,
                        focusedLabelColor = Color(0xFFFFC107),
                        unfocusedLabelColor = Color.LightGray,
                        errorLabelColor = Color.Red
                    )
                )

                if (showError) {
                    Text(
                        text = "IP o puerto inválido (ej: 10.0.2.2:8080)",
                        color = Color.Red,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Text(
                    text = "⚠️ Debes reiniciar la aplicación después de cambiar la IP",
                    color = Color(0xFFFFC107),
                    style = MaterialTheme.typography.bodySmall
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    TextButton(onClick = onBack) {
                        Text("Cancelar")
                    }

                    Button(
                        onClick = {

                            val regex =
                                Regex("^((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)\\.){3}(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d):(\\d{1,5})$")

                            if (!regex.matches(ip.trim())) {
                                showError = true
                                return@Button
                            }

                            val port = ip.substringAfter(":").toIntOrNull()

                            if (port == null || port !in 1..65535) {
                                showError = true
                                return@Button
                            }

                            viewModel.saveIp()
                            onBack()
                        }
                    ) {
                        Text("Guardar")
                    }
                }
            }
        }
    }
}