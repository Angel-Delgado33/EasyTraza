package cat.copernic.easytrazaandroid2.app.albaraproveidor.data.repository

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.ProveidorDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.remote.ProveidorApi
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository.ProveidorRepository

/**
 * Implementación del repositorio de proveedores.
 *
 * Actúa como capa intermedia entre la API remota y el dominio,
 * permitiendo obtener la lista de proveedores disponibles en el sistema.
 */
class ProveidorRepositoryImpl(
    private val api: ProveidorApi
) : ProveidorRepository {
    /**
     * Obtiene todos los proveedores registrados en el backend.
     *
     * @return Lista de [ProveidorDto] obtenida desde la API.
     */
    override suspend fun getAll(): List<ProveidorDto> {
        return api.getAll()
    }
}