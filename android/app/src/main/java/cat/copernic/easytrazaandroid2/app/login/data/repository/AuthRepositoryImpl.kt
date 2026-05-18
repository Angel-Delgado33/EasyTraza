package cat.copernic.easytrazaandroid2.app.login.data.repository

import cat.copernic.easytrazaandroid2.app.login.data.remote.AuthApi
import cat.copernic.easytrazaandroid2.app.login.data.dto.LoginRequest
import cat.copernic.easytrazaandroid2.app.login.domain.model.User
import cat.copernic.easytrazaandroid2.app.login.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val api: AuthApi
) : AuthRepository {

    override suspend fun getUsers(): List<User> {
        return api.getUsers().map {
            User(it.id, it.nombreCompleto, it.email)
        }
    }

    override suspend fun login(email: String): String {
        val response = api.login(
            LoginRequest(email, "1234") // password dummy
        )
        return response.token
    }
}