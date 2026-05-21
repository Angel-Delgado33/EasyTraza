package cat.copernic.easytrazaandroid2.app.lot.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cat.copernic.easytrazaandroid2.app.lot.presentation.viewmodel.LotViewModel

private val Bg = Color(0xFF120B08)
private val Gold = Color(0xFFFFD000)

@Composable
fun LotScreen(viewModel: LotViewModel) {

    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadLots()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Bg)
            .padding(horizontal = 16.dp)
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "LOTS",
            color = Gold,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (state.loading) {

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = Gold)
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {

            items(state.lots) { lot ->

                LotItem(
                    lot = lot,
                    onRequestChange = { _, newState ->

                        viewModel.changeLotState(
                            id = lot.id,
                            newState = newState
                        )
                    }
                )
            }
        }
    }

    // ================= DIALOG =================

    if (state.showConfirmDialog) {

        AlertDialog(
            onDismissRequest = {
                viewModel.dismissConfirm()
            },
            title = {
                Text("Conflicto de lote")
            },
            text = {
                Text(
                    "Ya existe un lote ABIERTO para esta materia prima.\n\n" +
                            "Si continúas, el anterior se cerrará automáticamente.\n\n" +
                            "¿Deseas continuar?"
                )
            },
            confirmButton = {

                Button(
                    onClick = {
                        viewModel.confirmForceChange()
                    }
                ) {
                    Text("Continuar")
                }
            },
            dismissButton = {

                Button(
                    onClick = {
                        viewModel.dismissConfirm()
                    }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}