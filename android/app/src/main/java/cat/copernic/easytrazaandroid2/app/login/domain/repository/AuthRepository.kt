package cat.copernic.easytrazaandroid2.app.login.domain.repository

import cat.copernic.easytrazaandroid2.app.login.domain.model.User
/**
 * Contrato del repositorio de autenticación dentro de la capa de dominio.
 *
 * Define las operaciones relacionadas con la autenticación de usuarios,
 * independientemente de su implementación (API, almacenamiento local, etc.).
 */
interface AuthRepository {
    /**
     * Obtiene la lista de usuarios del sistema.
     *
     * @return Lista de usuarios en formato de dominio [User].
     */
    suspend fun getUsers(): List<User>
    /**
     * Realiza el inicio de sesión de un usuario mediante su email.
     *
     * @param email Email del usuario que intenta autenticarse.
     * @return Token de autenticación devuelto por el backend.
     */
    suspend fun login(email: String): String
}