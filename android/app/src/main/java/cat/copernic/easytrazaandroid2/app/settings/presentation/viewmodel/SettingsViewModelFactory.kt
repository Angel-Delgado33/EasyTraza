package cat.copernic.easytrazaandroid2.app.settings.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import cat.copernic.easytrazaandroid2.app.settings.data.IpPreferences

/**
 * Factory encargado de crear instancias de [SettingsViewModel].
 *
 * Permite inyectar manualmente las dependencias necesarias sin utilizar
 * frameworks de inyección de dependencias, manteniendo el control explícito
 * de la creación del ViewModel dentro de la arquitectura MVVM.
 */
class SettingsViewModelFactory(
        private val prefs: IpPreferences
    ) : ViewModelProvider.Factory {
    /**
     * Crea una instancia del ViewModel solicitado.
     *
     * @throws ClassCastException si el ViewModel no es de tipo [SettingsViewModel].
     */
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return SettingsViewModel(prefs) as T
        }
    }