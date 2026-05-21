package cat.copernic.easytrazaandroid2.app.login.domain.repository

import cat.copernic.easytrazaandroid2.app.login.domain.model.User

interface AuthRepository {
    suspend fun getUsers(): List<User>
    suspend fun login(email: String): String
}