package cat.copernic.easytrazaandroid2.app.login.domain.usecase

import cat.copernic.easytrazaandroid2.app.login.domain.repository.AuthRepository

/**
 * Caso de uso encargado de realizar el inicio de sesión de un usuario.
 *
 * Encapsula la lógica de autenticación delegando en el repositorio,
 * manteniendo la capa de dominio independiente de la implementación
 * de la fuente de datos.
 */
class LoginUseCase(private val repo: AuthRepository) {
    /**
     * Ejecuta el proceso de login del usuario.
     *
     * @param email Email del usuario que intenta iniciar sesión.
     * @return Token de autenticación generado por el backend.
     */
    suspend operator fun invoke(email: String) = repo.login(email)
}