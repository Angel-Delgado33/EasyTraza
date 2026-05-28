package cat.copernic.easytrazaandroid2.app.login.data.repository

import cat.copernic.easytrazaandroid2.app.login.data.remote.AuthApi
import cat.copernic.easytrazaandroid2.app.login.data.dto.LoginRequest
import cat.copernic.easytrazaandroid2.app.login.domain.model.User
import cat.copernic.easytrazaandroid2.app.login.domain.repository.AuthRepository
/**
 * Implementación del repositorio de autenticación.
 *
 * Actúa como capa intermedia entre la API de autenticación y la capa de dominio,
 * encargándose de transformar los datos recibidos del backend a modelos de dominio
 * utilizados en la aplicación.
 */

class AuthRepositoryImpl(
    private val api: AuthApi
) : AuthRepository {
    /**
     * Obtiene la lista de usuarios desde el backend y la transforma
     * a modelos de dominio.
     *
     * @return Lista de [User] del sistema.
     */
    override suspend fun getUsers(): List<User> {
        return api.getUsers().map {
            User(it.id, it.nombreCompleto, it.email)
        }
    }
    /**
     * Realiza el login de un usuario mediante su email.
     *
     * Envía la petición al backend y devuelve el token de autenticación
     * si las credenciales son correctas.
     *
     * @param email Email del usuario que inicia sesión.
     * @return Token JWT devuelto por el backend.
     */
    override suspend fun login(email: String): String {

        val response = api.login(
            mapOf("email" to email)
        )

        return response.token
    }
}