package cat.copernic.easytrazaandroid2.app.settings.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cat.copernic.easytrazaandroid2.app.settings.data.IpPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
/**
 * ViewModel encargado de gestionar la configuración de la IP del servidor.
 *
 * Se encarga de:
 * - Cargar la IP guardada desde almacenamiento local
 * - Mantener el estado reactivo de la IP en la UI
 * - Validar el formato de la IP y el puerto antes de guardarlo
 * - Persistir los cambios en DataStore
 *
 * Actúa como intermediario entre la UI de settings y la capa de persistencia.
 */
class SettingsViewModel(
    private val prefs: IpPreferences
) : ViewModel() {

    private val _ip = MutableStateFlow("")
    val ip = _ip.asStateFlow()

    init {
        viewModelScope.launch {
            prefs.ipFlow.collect { savedIp ->
                _ip.value = savedIp
            }
        }
    }

    fun updateIp(newIp: String) {
        _ip.value = newIp
    }

    fun saveIp(onError: () -> Unit = {}) {

        val value = _ip.value.trim()

        val regex = Regex(
            "^((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)\\.){3}" +
                    "(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d):(\\d{1,5})$"
        )

        if (!regex.matches(value)) {
            onError()
            return
        }

        val port = value.substringAfter(":").toIntOrNull()

        if (port == null || port !in 1..65535) {
            onError()
            return
        }

        viewModelScope.launch {
            prefs.saveIp(value)
        }
    }
}