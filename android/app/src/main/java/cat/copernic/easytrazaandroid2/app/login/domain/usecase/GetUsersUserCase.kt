package cat.copernic.easytrazaandroid2.app.login.domain.usecase

import cat.copernic.easytrazaandroid2.app.login.domain.repository.AuthRepository
/**
 * Caso de uso encargado de obtener la lista de usuarios del sistema.
 *
 * Encapsula el acceso al repositorio de autenticación para mantener
 * la capa de dominio independiente de la fuente de datos.
 */
class GetUsersUseCase(private val repo: AuthRepository) {
    /**
     * Ejecuta el caso de uso y devuelve todos los usuarios disponibles.
     *
     * @return Lista de usuarios en formato de dominio.
     */
    suspend operator fun invoke() = repo.getUsers()
}