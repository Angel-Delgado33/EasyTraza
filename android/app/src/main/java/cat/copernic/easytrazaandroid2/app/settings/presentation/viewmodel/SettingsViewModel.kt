package cat.copernic.easytrazaandroid2.app.settings.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cat.copernic.easytrazaandroid2.app.settings.data.IpPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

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

    fun saveIp() {
        viewModelScope.launch {
            prefs.saveIp(_ip.value)
        }
    }
}