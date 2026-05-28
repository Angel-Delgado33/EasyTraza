package cat.copernic.easytrazaandroid2.app.lot.presentation.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import cat.copernic.easytrazaandroid2.R
import cat.copernic.easytrazaandroid2.app.lot.domain.model.Lot

private val BgCard = Color(0x59000000)
private val Border = Color(0x26FFD000)
private val Gold = Color(0xFFFFD000)
private val Text = Color.White

private val Abierto = Color(0xFF2F7D32)
private val Disponible = Color(0xFFD6A300)
private val Acabado = Color(0xFFB33A3A)

private fun estadoColor(estado: String) = when (estado) {
    "ABIERTO" -> Abierto
    "DISPONIBLE" -> Disponible
    "ACABADO" -> Acabado
    else -> Color.Gray
}

@Composable
fun LotItem(
    lot: Lot,
    onRequestChange: (Lot, String) -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = BgCard
        ),
        border = BorderStroke(1.dp, Border),
        shape = RoundedCornerShape(12.dp)
    ) {

        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            Text(
                text = stringResource(R.string.c_digo2, lot.codigo),
                color = Gold
            )

            Text(
                text = stringResource(R.string.materia, lot.materia),
                color = Text
            )

            Text(
                text = stringResource(R.string.cantidad2, lot.cantidad),
                color = Text
            )

            Text(
                text = stringResource(R.string.caducidad, lot.caducidad ?: "-"),
                color = Text
            )

            Spacer(modifier = Modifier.height(8.dp))

            var expanded by remember { mutableStateOf(false) }

            Box {

                Button(
                    enabled = lot.estado != "ACABADO",
                    onClick = {
                        expanded = true
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = estadoColor(lot.estado),
                        contentColor = Color.White,
                        disabledContainerColor = Acabado,
                        disabledContentColor = Color.White
                    )
                ) {
                    Text(lot.estado)
                }

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = {
                        expanded = false
                    },
                    containerColor = Color(0xFF1A0F0A)
                ) {

                    listOf(
                        "ABIERTO",
                        "DISPONIBLE",
                        "ACABADO"
                    ).forEach { state ->

                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = state,
                                    color = Text
                                )
                            },
                            onClick = {
                                expanded = false
                                onRequestChange(lot, state)
                            }
                        )
                    }
                }
            }
        }
    }
}