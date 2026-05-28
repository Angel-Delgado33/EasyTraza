package cat.copernic.easytrazaandroid2.app.lot.domain.usecase

import cat.copernic.easytrazaandroid2.app.lot.domain.repository.LotRepository

/**
 * Caso de uso encargado de obtener la lista de lotes disponibles.
 *
 * Encapsula el acceso al repositorio de lotes para mantener la capa de dominio
 * independiente de la fuente de datos.
 */
class GetLotsUseCase(private val repo: LotRepository) {
    /**
     * Ejecuta el caso de uso y devuelve todos los lotes disponibles.
     *
     * @return Lista de lotes en formato de dominio.
     */
    suspend operator fun invoke() = repo.getLots()
}