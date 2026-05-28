package cat.copernic.easytrazaandroid2.app.albaraproveidor.presentation.components

import android.app.DatePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import cat.copernic.easytrazaandroid2.R
import java.util.Calendar

private val BgCard = Color(0xFF1A0F0A)
private val Gold = Color(0xFFFFD000)
private val White = Color.White

@Composable
fun DatePickerField(
    value: String,
    onDateSelected: (String) -> Unit
) {
    val context = LocalContext.current
    val calendar = remember { Calendar.getInstance() }

    TextField(
        value = value,
        onValueChange = {},
        label = { Text(stringResource(R.string.fecha)) },
        modifier = Modifier.fillMaxWidth(),
        readOnly = true,
        colors = TextFieldDefaults.colors(
            focusedTextColor = White,
            unfocusedTextColor = White,
            focusedContainerColor = BgCard,
            unfocusedContainerColor = BgCard,
            focusedLabelColor = Gold,
            unfocusedLabelColor = Color(0x99FFD000),
            cursorColor = Gold,
            focusedIndicatorColor = Gold,
            unfocusedIndicatorColor = Color(0x33FFD000)
        ),
        trailingIcon = {
            IconButton(onClick = {
                DatePickerDialog(
                    context,
                    { _, year, month, day ->
                        val fecha = "%04d-%02d-%02d".format(year, month + 1, day)
                        onDateSelected(fecha)
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
                ).show()
            }) {
                Icon(
                    imageVector = Icons.Filled.DateRange,
                    contentDescription = stringResource(R.string.seleccionar_fecha),
                    tint = Gold
                )
            }
        }
    )
}