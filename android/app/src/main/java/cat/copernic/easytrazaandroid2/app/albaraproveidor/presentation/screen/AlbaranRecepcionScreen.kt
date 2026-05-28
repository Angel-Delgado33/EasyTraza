package cat.copernic.easytrazaandroid2.app.albaraproveidor.presentation.screen

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import cat.copernic.easytrazaandroid2.R
import cat.copernic.easytrazaandroid2.app.albaraproveidor.presentation.components.DatePickerField
import cat.copernic.easytrazaandroid2.app.albaraproveidor.presentation.components.SearchableDropdown
import cat.copernic.easytrazaandroid2.app.albaraproveidor.presentation.viewmodel.AlbaranViewModel
import java.io.File
import java.io.FileOutputStream

private val Bg = Color(0xFF120B08)
private val CardBg = Color(0xFF1A0F0A)
private val Gold = Color(0xFFFFD000)
private val White = Color.White

@Composable
fun AlbaranRecepcionScreen(
    viewModel: AlbaranViewModel
) {
    val state by viewModel.state.collectAsState()
    val draft = state.draft

    val scrollState = rememberScrollState()
    val context = LocalContext.current

    // ================= GALERÍA =================
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->

        uri?.let {

            val inputStream = context.contentResolver.openInputStream(it)

            val file = File(
                context.cacheDir,
                context.getString(R.string.albaran_jpg, System.currentTimeMillis())
            )

            val outputStream = FileOutputStream(file)

            inputStream?.copyTo(outputStream)

            inputStream?.close()
            outputStream.close()

            viewModel.onPhotoTaken(file)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Bg)
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {

        // ================= OCR =================
        Button(
            onClick = {
                galleryLauncher.launch("image/*")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = CardBg,
                contentColor = Gold
            )
        ) {
            Text(stringResource(R.string.escanear_albar_n))
        }

        Spacer(Modifier.height(12.dp))

        if (state.loading) {
            CircularProgressIndicator(color = Gold)
            Spacer(Modifier.height(12.dp))
        }

        // ================= NÚMERO =================
        TextField(
            value = draft.numeroAlbara,
            onValueChange = viewModel::updateNumero,
            label = { Text(stringResource(R.string.n_mero_albar_n)) },
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                focusedTextColor = White,
                unfocusedTextColor = White,
                focusedContainerColor = CardBg,
                unfocusedContainerColor = CardBg,
                focusedLabelColor = Gold,
                unfocusedLabelColor = Color(0x99FFD000),
                cursorColor = Gold,
                focusedIndicatorColor = Gold,
                unfocusedIndicatorColor = Color(0x33FFD000)
            )
        )

        Spacer(Modifier.height(8.dp))

        // ================= FECHA =================
        DatePickerField(
            value = draft.dataEntrada,
            onDateSelected = viewModel::updateFecha
        )

        Spacer(Modifier.height(8.dp))

        // ================= PROVEEDOR =================
        SearchableDropdown(
            items = state.proveedores,
            selectedText = draft.proveidorNom ?: "",
            onTextChange = { text ->
                viewModel.updateProveedor(null, text)
            },
            onItemSelected = { proveedor ->
                viewModel.updateProveedor(proveedor.id, proveedor.nombre)
            },
            label = stringResource(R.string.proveedor),
            itemText = { it.nombre }
        )

        Spacer(Modifier.height(16.dp))

        // ================= BOTÓN AÑADIR =================
        Button(
            onClick = { viewModel.addLote() },
            colors = ButtonDefaults.buttonColors(
                containerColor = CardBg,
                contentColor = Gold
            )
        ) {
            Text(stringResource(R.string.a_adir_lote))
        }

        Spacer(Modifier.height(12.dp))

        // ================= LOTES =================
        draft.lots.forEachIndexed { index, lot ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp),
                colors = CardDefaults.cardColors(
                    containerColor = CardBg
                )
            ) {

                Column(modifier = Modifier.padding(12.dp)) {

                    TextField(
                        value = lot.codigo,
                        onValueChange = { value ->
                            viewModel.updateLote(index) {
                                it.copy(codigo = value)
                            }
                        },
                        label = { Text(stringResource(R.string.c_digo)) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.colors(
                            focusedTextColor = White,
                            unfocusedTextColor = White,
                            focusedContainerColor = CardBg,
                            unfocusedContainerColor = CardBg,
                            focusedLabelColor = Gold,
                            unfocusedLabelColor = Color(0x99FFD000),
                            cursorColor = Gold,
                            focusedIndicatorColor = Gold,
                            unfocusedIndicatorColor = Color(0x33FFD000)
                        )
                    )

                    Spacer(Modifier.height(6.dp))

                    SearchableDropdown(
                        items = state.materias,
                        selectedText = lot.materiaNom,
                        onTextChange = { text ->
                            viewModel.updateLote(index) {
                                it.copy(materiaNom = text)
                            }
                        },
                        onItemSelected = { materia ->
                            viewModel.updateLote(index) {
                                it.copy(
                                    materiaId = materia.id,
                                    materiaNom = materia.nombre
                                )
                            }
                        },
                        label = stringResource(R.string.materia_prima),
                        itemText = { it.nombre }
                    )

                    Spacer(Modifier.height(6.dp))

                    TextField(
                        value = lot.cantidad,
                        onValueChange = { value ->
                            viewModel.updateLote(index) {
                                it.copy(cantidad = value)
                            }
                        },
                        label = { Text(stringResource(R.string.cantidad)) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.colors(
                            focusedTextColor = White,
                            unfocusedTextColor = White,
                            focusedContainerColor = CardBg,
                            unfocusedContainerColor = CardBg,
                            focusedLabelColor = Gold,
                            unfocusedLabelColor = Color(0x99FFD000),
                            cursorColor = Gold,
                            focusedIndicatorColor = Gold,
                            unfocusedIndicatorColor = Color(0x33FFD000)
                        )
                    )

                    Spacer(Modifier.height(8.dp))

                    Button(
                        onClick = { viewModel.removeLote(index) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFB33A3A),
                            contentColor = White
                        )
                    ) {
                        Text(stringResource(R.string.eliminar_lote))
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = { viewModel.confirmarRecepcion() },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Gold,
                contentColor = Bg
            )
        ) {
            Text(stringResource(R.string.confirmar_albar_n))
        }

        state.error?.let {
            Spacer(Modifier.height(10.dp))
            Text(text = it, color = Color.Red)
        }

        if (state.success) {
            Spacer(Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.guardado_correctamente),
                color = Color(0xFF2E7D32)
            )
        }
    }
}