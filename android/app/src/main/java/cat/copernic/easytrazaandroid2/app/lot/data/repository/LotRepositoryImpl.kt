package cat.copernic.easytrazaandroid2.app.lot.data.repository

import cat.copernic.easytrazaandroid2.app.lot.data.remote.LotApi
import cat.copernic.easytrazaandroid2.app.lot.data.mapper.toDomain
import cat.copernic.easytrazaandroid2.app.lot.domain.model.ChangeStateResponse
import cat.copernic.easytrazaandroid2.app.lot.domain.model.Lot
import cat.copernic.easytrazaandroid2.app.lot.domain.repository.LotRepository
/**
 * Implementación del repositorio de lotes.
 *
 * Actúa como capa intermedia entre la API y el dominio, encargándose de obtener
 * los datos de los lotes desde el backend y transformarlos al modelo de dominio.
 */
class LotRepositoryImpl(
    private val api: LotApi
) : LotRepository {
    /**
     * Obtiene la lista de lotes desde el backend y los convierte a modelo de dominio.
     *
     * @return Lista de [Lot] transformada desde los DTOs recibidos.
     */
    override suspend fun getLots(): List<Lot> {
        return api.getLots()
            .map { it.toDomain() }
    }
    /**
     * Cambia el estado de un lote específico en el backend.
     *
     * @param id Identificador del lote.
     * @param state Nuevo estado a asignar al lote.
     * @param force Indica si se fuerza el cambio de estado ignorando validaciones.
     * @return Respuesta del backend con el resultado de la operación.
     */
    override suspend fun changeState(
        id: Long,
        state: String,
        force: Boolean
    ): ChangeStateResponse {
        return api.changeState(id, state, force)
    }
}