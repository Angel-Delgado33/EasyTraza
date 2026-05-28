package cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.ProveidorDto

/**
 * Contrato del repositorio de proveedores dentro de la capa de dominio.
 *
 * Define las operaciones relacionadas con la obtención de proveedores,
 * independientemente de su origen de datos (API u otras fuentes).
 */
interface ProveidorRepository {
    /**
     * Obtiene todos los proveedores disponibles en el sistema.
     *
     * @return Lista de [ProveidorDto] procedente de la capa de datos.
     */
    suspend fun getAll(): List<ProveidorDto>
}