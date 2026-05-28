package cat.copernic.easytrazaandroid2.app.login.presentation.state

import cat.copernic.easytrazaandroid2.app.login.domain.model.User

data class LoginState(
    val users: List<User> = emptyList(),
    val loading: Boolean = false,
    val error: String? = null,

    val showIpDialog: Boolean = false,
    val ipInput: String = "",
    val currentIp: String = ""
)