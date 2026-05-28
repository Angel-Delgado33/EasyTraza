package cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.MateriaPrimaDto
/**
 * Contrato del repositorio de Materia Prima dentro de la capa de dominio.
 *
 * Define las operaciones relacionadas con la obtención de materias primas
 * disponibles en el sistema, independientemente de su fuente de datos.
 */
interface MateriaPrimaRepository {
    /**
     * Obtiene todas las materias primas disponibles.
     *
     * @return Lista de [MateriaPrimaDto] procedente de la capa de datos.
     */
    suspend fun getAll(): List<MateriaPrimaDto>
}