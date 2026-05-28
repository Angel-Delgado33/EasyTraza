package cat.copernic.easytrazaandroid2.app.lot.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cat.copernic.easytrazaandroid2.R
import cat.copernic.easytrazaandroid2.app.lot.presentation.viewmodel.LotViewModel
import java.util.Calendar

private val Bg = Color(0xFF120B08)
private val CardBg = Color(0xFF1A0F0A)
private val Gold = Color(0xFFFFD000)
private val White = Color.White

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LotScreen(viewModel: LotViewModel) {

    val state by viewModel.state.collectAsState()

    var showFilters by remember { mutableStateOf(false) }
    var materiaExpanded by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }

    val datePickerState = rememberDatePickerState()

    LaunchedEffect(Unit) {
        viewModel.loadLots()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Bg)
            .padding(horizontal = 16.dp)
    ) {

        Spacer(Modifier.height(40.dp))

        Text(
            text = stringResource(R.string.lotes),
            color = Gold,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))

        // ================= BOTÓN FILTROS =================
        Button(
            onClick = { showFilters = !showFilters },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = CardBg,
                contentColor = Gold
            )
        ) {
            Text(
                if (showFilters)
                    stringResource(R.string.ocultar_filtros)
                else
                    stringResource(R.string.mostrar_filtros)
            )
        }

        Spacer(Modifier.height(10.dp))

        // ================= FILTROS =================
        if (showFilters) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CardBg)
                    .padding(12.dp)
            ) {

                // 🔎 CÓDIGO
                OutlinedTextField(
                    value = state.searchText,
                    onValueChange = viewModel::updateSearch,
                    label = { Text(stringResource(R.string.c_digo_lote)) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = TextFieldDefaults.colors(
                        focusedTextColor = White,
                        unfocusedTextColor = White,
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedLabelColor = Gold,
                        unfocusedLabelColor = Color(0x99FFD000),
                        cursorColor = Gold,
                        focusedIndicatorColor = Gold,
                        unfocusedIndicatorColor = Color(0x33FFD000)
                    )
                )

                Spacer(Modifier.height(10.dp))

                // ================= MATERIA PRIMA =================
                Box {

                    val materias = state.lots
                        .map { it.materia }
                        .distinct()
                        .filter {
                            it.contains(state.selectedMateria, true)
                        }

                    OutlinedTextField(
                        value = state.selectedMateria,
                        onValueChange = {

                            viewModel.updateMateria(it)

                            materiaExpanded =
                                it.isNotBlank() && materias.isNotEmpty()
                        },
                        label = { Text(stringResource(R.string.materia_prima2)) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        colors = TextFieldDefaults.colors(
                            focusedTextColor = White,
                            unfocusedTextColor = White,
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedLabelColor = Gold,
                            unfocusedLabelColor = Color(0x99FFD000),
                            cursorColor = Gold,
                            focusedIndicatorColor = Gold,
                            unfocusedIndicatorColor = Color(0x33FFD000)
                        )
                    )

                    DropdownMenu(
                        expanded = materiaExpanded,
                        onDismissRequest = {
                            materiaExpanded = false
                        },
                        containerColor = CardBg
                    ) {

                        materias.forEach { materia ->

                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = materia,
                                        color = White
                                    )
                                },
                                onClick = {

                                    viewModel.updateMateria(materia)

                                    materiaExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(Modifier.height(10.dp))

                // ================= ESTADO =================
                FilterDropdown(
                    label = "Estado",
                    value = state.selectedEstado,
                    options = listOf(
                        "ABIERTO",
                        "DISPONIBLE",
                        "ACABADO"
                    ),
                    onSelect = viewModel::updateEstado
                )

                Spacer(Modifier.height(10.dp))

                // ================= FECHA =================
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CardBg)
                        .clickable {
                            showDatePicker = true
                        }
                        .padding(16.dp)
                ) {

                    Text(
                        text =
                            if (state.selectedFechaEntrada.isBlank())
                                stringResource(R.string.fecha_albar_n)
                            else
                                state.selectedFechaEntrada,
                        color =
                            if (state.selectedFechaEntrada.isBlank())
                                Color(0x99FFD000)
                            else
                                Gold
                    )
                }

                Spacer(Modifier.height(16.dp))

                // ================= LIMPIAR FILTROS =================
                Button(
                    onClick = {
                        viewModel.clearFilters()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Gold,
                        contentColor = Bg
                    )
                ) {
                    Text(stringResource(R.string.limpiar_filtros))
                }
            }
        }

        Spacer(Modifier.height(10.dp))

        // ================= LISTA =================
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {

            items(state.filteredLots) { lot ->

                LotItem(
                    lot = lot,
                    onRequestChange = { _, newState ->
                        viewModel.changeLotState(
                            lot.id,
                            newState
                        )
                    }
                )
            }
        }
    }

    // ================= DATE PICKER =================
    if (showDatePicker) {

        DatePickerDialog(
            onDismissRequest = {
                showDatePicker = false
            },
            colors = DatePickerDefaults.colors(
                containerColor = CardBg
            ),

            confirmButton = {

                Button(
                    onClick = {

                        val millis =
                            datePickerState.selectedDateMillis

                        if (millis != null) {

                            val calendar =
                                Calendar.getInstance()

                            calendar.timeInMillis = millis

                            val date = String.format(
                                "%04d-%02d-%02d",
                                calendar.get(Calendar.YEAR),
                                calendar.get(Calendar.MONTH) + 1,
                                calendar.get(Calendar.DAY_OF_MONTH)
                            )

                            viewModel.updateFechaEntrada(date)
                        }

                        showDatePicker = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Gold,
                        contentColor = Bg
                    )
                ) {
                    Text(stringResource(R.string.ok))
                }
            },

            dismissButton = {

                Button(
                    onClick = {
                        showDatePicker = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CardBg,
                        contentColor = Gold
                    )
                ) {
                    Text(stringResource(R.string.cancelar))
                }
            }
        ) {

            DatePicker(
                state = datePickerState,
                colors = DatePickerDefaults.colors(
                    containerColor = CardBg,
                    titleContentColor = Gold,
                    headlineContentColor = Gold,
                    weekdayContentColor = White,
                    dayContentColor = White,
                    selectedDayContainerColor = Gold,
                    selectedDayContentColor = Bg,
                    todayContentColor = Gold
                )
            )
        }
    }

    // ================= DIALOG =================
    if (state.showConfirmDialog) {

        AlertDialog(
            onDismissRequest = viewModel::dismissConfirm,

            containerColor = CardBg, // 🔥 fondo oscuro de tu app

            title = {
                Text(
                    stringResource(R.string.conflicto_de_lote),
                    color = Gold
                )
            },

            text = {
                Text(
                    stringResource(R.string.ya_existe_un_lote_abierto),
                    color = White
                )
            },

            confirmButton = {
                Button(
                    onClick = viewModel::confirmForceChange,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Gold,
                        contentColor = Bg
                    )
                ) {
                    Text(stringResource(R.string.continuar))
                }
            },

            dismissButton = {
                Button(
                    onClick = viewModel::dismissConfirm,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CardBg,
                        contentColor = Gold
                    )
                ) {
                    Text(stringResource(R.string.cancelar2))
                }
            }
        )
    }
}