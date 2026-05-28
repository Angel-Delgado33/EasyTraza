package cat.copernic.easytrazaandroid2.app.albaraproveidor.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

private val BgCard = Color(0xFF1A0F0A)
private val Gold = Color(0xFFFFD000)
private val White = Color.White

@Composable
fun <T> SearchableDropdown(
    items: List<T>,
    selectedText: String,
    onTextChange: (String) -> Unit,
    onItemSelected: (T) -> Unit,
    label: String,
    itemText: (T) -> String
) {
    var expanded by remember { mutableStateOf(false) }

    val filteredItems = remember(selectedText, items) {
        if (selectedText.isBlank()) items
        else items.filter {
            itemText(it).contains(selectedText, ignoreCase = true)
        }
    }

    Column {

        TextField(
            value = selectedText,
            onValueChange = {
                onTextChange(it)
                expanded = true
            },
            label = { Text(label) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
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
            )
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.fillMaxWidth(),
            containerColor = BgCard
        ) {
            filteredItems.take(7).forEach { item ->
                DropdownMenuItem(
                    text = { Text(itemText(item), color = White) },
                    onClick = {
                        onItemSelected(item)
                        expanded = false
                    }
                )
            }
        }
    }
}