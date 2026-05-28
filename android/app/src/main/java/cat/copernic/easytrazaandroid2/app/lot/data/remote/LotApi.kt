package cat.copernic.easytrazaandroid2.app.lot.data.remote

import cat.copernic.easytrazaandroid2.app.lot.data.dto.LotDto
import cat.copernic.easytrazaandroid2.app.lot.domain.model.ChangeStateResponse
import cat.copernic.easytrazaandroid2.app.lot.domain.model.Lot
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.Path
import retrofit2.http.Query
/**
 * API de acceso a los datos de lotes.
 *
 * Define los endpoints utilizados para consultar y modificar el estado
 * de los lotes en el sistema a través del backend.
 */
interface LotApi {
    /**
     * Obtiene la lista de todos los lotes disponibles en el sistema.
     *
     * @return Lista de [LotDto] obtenida desde el backend.
     */
    @GET("api/lots")
    suspend fun getLots(): List<LotDto>
    /**
     * Cambia el estado de un lote concreto.
     *
     * @param id Identificador del lote.
     * @param estat Nuevo estado a asignar al lote.
     * @param forzar Indica si se fuerza el cambio de estado ignorando validaciones del backend.
     * @return Respuesta del backend con el resultado del cambio de estado.
     */
    @PATCH("api/lots/{id}/estat")
    suspend fun changeState(
        @Path("id") id: Long,
        @Query("estat") estat: String,
        @Query("forzar") forzar: Boolean = false
    ): ChangeStateResponse
}