package cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.usecase

import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository.ProveidorRepository
/**
 * Caso de uso encargado de obtener la lista de proveedores disponibles.
 *
 * Encapsula el acceso al repositorio de proveedores para mantener
 * la lógica de dominio desacoplada de la fuente de datos.
 */
class GetProveedoresUseCase(
    private val repo: ProveidorRepository
) {
    /**
     * Ejecuta el caso de uso y devuelve todos los proveedores disponibles.
     *
     * @return Lista de proveedores obtenida desde el repositorio.
     */
    suspend operator fun invoke() = repo.getAll()
}