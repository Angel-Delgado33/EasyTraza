package cat.copernic.easytrazaandroid2.app.lot.domain.repository

import cat.copernic.easytrazaandroid2.app.lot.domain.model.ChangeStateResponse
import cat.copernic.easytrazaandroid2.app.lot.domain.model.Lot
/**
 * Contrato del repositorio de lotes dentro de la capa de dominio.
 *
 * Define las operaciones relacionadas con la gestión de lotes,
 * independientemente de su origen de datos (API, base de datos, etc.).
 */
interface LotRepository {
    /**
     * Obtiene la lista de lotes disponibles en el sistema.
     *
     * @return Lista de lotes en formato de dominio [Lot].
     */
    suspend fun getLots(): List<Lot>
    /**
     * Cambia el estado de un lote específico.
     *
     * @param id Identificador del lote.
     * @param state Nuevo estado a asignar.
     * @param force Indica si se fuerza el cambio ignorando validaciones del backend.
     * @return Respuesta del backend con el resultado de la operación.
     */
    suspend fun changeState(id: Long, state: String, force: Boolean): ChangeStateResponse
}