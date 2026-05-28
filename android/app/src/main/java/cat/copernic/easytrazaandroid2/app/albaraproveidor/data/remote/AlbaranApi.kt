package cat.copernic.easytrazaandroid2.app.albaraproveidor.data.remote

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.AlbaraProveidorDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.MateriaPrimaDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.ProveidorDto
import okhttp3.MultipartBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface AlbaranApi {

    @Multipart
    @POST("/api/ocr/albaran/parse")
    suspend fun parseAlbaran(
        @Part file: MultipartBody.Part
    ): AlbaraProveidorDto

    @POST("/api/albaranes")
    suspend fun crearAlbaran(
        @Body dto: AlbaraProveidorDto
    )
}