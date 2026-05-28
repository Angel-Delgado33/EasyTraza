package cat.copernic.easytrazaandroid2.app.login.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import cat.copernic.easytrazaandroid2.app.login.domain.usecase.GetUsersUseCase
import cat.copernic.easytrazaandroid2.app.login.domain.usecase.LoginUseCase
import cat.copernic.easytrazaandroid2.app.settings.data.GetIpUseCase
import cat.copernic.easytrazaandroid2.app.settings.data.IpPreferences
import cat.copernic.easytrazaandroid2.app.data.remote.RepositoryProvider
import cat.copernic.easytrazaandroid2.app.settings.data.SetIpUseCase
/**
 * Factory encargado de crear instancias de [LoginViewModel] con sus dependencias.
 *
 * Permite inyectar manualmente los casos de uso y el repositorio sin utilizar
 * frameworks de inyección de dependencias, facilitando el control de la creación
 * del ViewModel dentro de la arquitectura MVVM.
 */
class LoginViewModelFactory(
    private val repoProvider: RepositoryProvider,
    private val getIpUseCase: GetIpUseCase,
    private val setIpUseCase: SetIpUseCase
) : ViewModelProvider.Factory {
    /**
     * Crea una instancia del ViewModel solicitado.
     *
     * @throws ClassCastException si el ViewModel no es de tipo [LoginViewModel].
     */
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return LoginViewModel(
            repoProvider,
            getIpUseCase,
            setIpUseCase
        ) as T
    }
}