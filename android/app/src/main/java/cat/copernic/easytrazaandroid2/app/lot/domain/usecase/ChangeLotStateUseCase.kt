package cat.copernic.easytrazaandroid2.app.lot.domain.usecase

import cat.copernic.easytrazaandroid2.app.lot.domain.repository.LotRepository
/**
 * Caso de uso encargado de cambiar el estado de un lote.
 *
 * Encapsula la lógica de negocio relacionada con la actualización del estado
 * de un lote, delegando la operación al repositorio correspondiente.
 */
class ChangeLotStateUseCase(private val repo: LotRepository) {
    /**
     * Ejecuta el cambio de estado de un lote.
     *
     * @param id Identificador del lote.
     * @param state Nuevo estado a asignar.
     * @param force Indica si se fuerza el cambio ignorando validaciones del backend.
     * @return Respuesta del backend con el resultado de la operación.
     */
    suspend operator fun invoke(id: Long, state: String, force: Boolean) =
        repo.changeState(id, state, force)
}