package cat.copernic.easytrazaandroid2.app.lot.presentation.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import cat.copernic.easytrazaandroid2.R

@Composable
fun FilterDropdown(
    label: String,
    value: String?,
    options: List<String>,
    onSelect: (String?) -> Unit
) {

    var expanded by remember { mutableStateOf(false) }

    Box {

        Button(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1A0F0A),
                contentColor = Color(0xFFFFD000)
            )
        ) {
            Text(value ?: label)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            containerColor = Color(0xFF1A0F0A)
        ) {

            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option, color = Color.White) },
                    onClick = {
                        expanded = false
                        onSelect(option)
                    }
                )
            }

            DropdownMenuItem(
                text = { Text(stringResource(R.string.todos), color = Color(0xFFFFD000)) },
                onClick = {
                    expanded = false
                    onSelect(null)
                }
            )
        }
    }
}