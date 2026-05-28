package cat.copernic.easytrazaandroid2.app.albaraproveidor.data.repository

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.MateriaPrimaDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.remote.MateriaPrimaApi
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository.MateriaPrimaRepository

/**
 * Implementación del repositorio de Materia Prima.
 *
 * Actúa como capa intermedia entre la API remota y la capa de dominio,
 * encargándose de obtener la lista de materias primas disponibles en el sistema.
 */
class MateriaPrimaRepositoryImpl(
    private val api: MateriaPrimaApi
) : MateriaPrimaRepository {
    /**
     * Obtiene todas las materias primas disponibles desde el backend.
     *
     * @return Lista de [MateriaPrimaDto] recibida desde la API.
     */
    override suspend fun getAll(): List<MateriaPrimaDto> {
        return api.getAll()
    }
}