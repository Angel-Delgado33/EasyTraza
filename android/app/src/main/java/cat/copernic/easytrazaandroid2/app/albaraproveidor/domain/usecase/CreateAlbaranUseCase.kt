package cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.usecase

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.AlbaraProveidorDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.repository.AlbaranRepositoryImpl
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository.AlbaranRepository
/**
 * Caso de uso encargado de la creación de un albarán en el sistema.
 *
 * Encapsula la lógica necesaria para enviar un [AlbaraProveidorDto] al repositorio,
 * manteniendo la capa de dominio independiente de la implementación de datos.
 */
class CreateAlbaranUseCase(
    private val repo: AlbaranRepository
){
    /**
     * Ejecuta el caso de uso para crear un albarán en el backend.
     *
     * @param dto Datos del albarán a crear.
     */
    suspend operator fun invoke(dto: AlbaraProveidorDto) =
        repo.crearAlbaran(dto)
}