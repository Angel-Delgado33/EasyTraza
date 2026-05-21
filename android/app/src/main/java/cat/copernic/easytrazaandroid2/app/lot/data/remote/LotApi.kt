package cat.copernic.easytrazaandroid2.app.lot.data.remote

import cat.copernic.easytrazaandroid2.app.lot.data.dto.LotDto
import cat.copernic.easytrazaandroid2.app.lot.domain.model.ChangeStateResponse
import cat.copernic.easytrazaandroid2.app.lot.domain.model.Lot
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.Path
import retrofit2.http.Query

interface LotApi {

    @GET("api/lots")
    suspend fun getLots(): List<LotDto>

    @PATCH("api/lots/{id}/estat")
    suspend fun changeState(
        @Path("id") id: Long,
        @Query("estat") estat: String,
        @Query("forzar") forzar: Boolean = false
    ): ChangeStateResponse
}