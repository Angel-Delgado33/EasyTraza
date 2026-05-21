package cat.copernic.easytrazaandroid2.app.login.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cat.copernic.easytrazaandroid2.app.login.domain.usecase.GetUsersUseCase
import cat.copernic.easytrazaandroid2.app.login.domain.usecase.LoginUseCase
import cat.copernic.easytrazaandroid2.app.login.presentation.state.LoginState
import cat.copernic.easytrazaandroid2.app.settings.data.GetIpUseCase
import cat.copernic.easytrazaandroid2.app.settings.data.IpPreferences
import cat.copernic.easytrazaandroid2.app.data.remote.RepositoryProvider
import cat.copernic.easytrazaandroid2.app.settings.data.SetIpUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val repoProvider: RepositoryProvider,
    private val getIpUseCase: GetIpUseCase,
    private val setIpUseCase: SetIpUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()

    init {
        loadUsers()
        observeIp()
    }

    private fun observeIp() {
        viewModelScope.launch {
            getIpUseCase().collect { ip ->
                _state.value = _state.value.copy(
                    currentIp = ip,
                    ipInput = ip
                )

                loadUsers() //  recarga automática al cambiar IP
            }
        }
    }

    private fun loadUsers() {
        viewModelScope.launch {
            _state.value = _state.value.copy(loading = true)

            try {
                val repo = repoProvider.authRepository
                val users = GetUsersUseCase(repo)()

                _state.value = _state.value.copy(
                    users = users,
                    loading = false,
                    error = null
                )

            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    loading = false,
                    error = "Error de conexión"
                )
            }
        }
    }

    fun login(email: String, onSuccess: (String) -> Unit) {
        viewModelScope.launch {
            try {
                val repo = repoProvider.authRepository
                val token = LoginUseCase(repo)(email)

                // 🔥 GUARDAR TOKEN GLOBAL
                cat.copernic.easytrazaandroid2.app.data.remote.SessionManager.token = token

                onSuccess(token)

            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    error = e.message ?: "Error login"
                )
            }
        }
    }

    fun openIpDialog() {
        println("OPEN DIALOG CALLED")
        _state.value = _state.value.copy(showIpDialog = true)
    }

    fun closeIpDialog() {
        _state.value = _state.value.copy(showIpDialog = false)
    }

    fun updateIpInput(ip: String) {
        _state.value = _state.value.copy(ipInput = ip)
    }

    fun saveIp(ip: String) {
        viewModelScope.launch {
            setIpUseCase(ip)

            _state.value = _state.value.copy(
                showIpDialog = false
            )

            loadUsers()
        }
    }
}