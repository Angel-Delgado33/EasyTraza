package cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.usecase

import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository.MateriaPrimaRepository

/**
 * Caso de uso encargado de obtener la lista de materias primas disponibles.
 *
 * Encapsula la lógica de acceso a datos a través del repositorio,
 * manteniendo la capa de dominio independiente de la fuente de datos.
 */
class GetMateriasUseCase(
    private val repo: MateriaPrimaRepository
) {
    /**
     * Ejecuta el caso de uso y devuelve todas las materias primas disponibles.
     *
     * @return Lista de materias primas obtenida desde el repositorio.
     */
    suspend operator fun invoke() = repo.getAll()
}