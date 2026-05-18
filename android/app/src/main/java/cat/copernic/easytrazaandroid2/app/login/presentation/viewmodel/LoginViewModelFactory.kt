package cat.copernic.easytrazaandroid2.app.login.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import cat.copernic.easytrazaandroid2.app.login.domain.usecase.GetUsersUseCase
import cat.copernic.easytrazaandroid2.app.login.domain.usecase.LoginUseCase
import cat.copernic.easytrazaandroid2.app.settings.data.GetIpUseCase
import cat.copernic.easytrazaandroid2.app.settings.data.IpPreferences
import cat.copernic.easytrazaandroid2.app.settings.data.RepositoryProvider
import cat.copernic.easytrazaandroid2.app.settings.data.SetIpUseCase

class LoginViewModelFactory(
    private val repoProvider: RepositoryProvider,
    private val getIpUseCase: GetIpUseCase,
    private val setIpUseCase: SetIpUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return LoginViewModel(
            repoProvider,
            getIpUseCase,
            setIpUseCase
        ) as T
    }
}