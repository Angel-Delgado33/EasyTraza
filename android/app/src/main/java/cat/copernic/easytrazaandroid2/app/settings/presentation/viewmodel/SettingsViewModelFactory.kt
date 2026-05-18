package cat.copernic.easytrazaandroid2.app.settings.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import cat.copernic.easytrazaandroid2.app.settings.data.IpPreferences


class SettingsViewModelFactory(
        private val prefs: IpPreferences
    ) : ViewModelProvider.Factory {

        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return SettingsViewModel(prefs) as T
        }
    }