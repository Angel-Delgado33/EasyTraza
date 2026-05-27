package cat.copernic.easytrazaandroid2.app.albaraproveidor.data.remote



import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.ProveidorDto
import retrofit2.http.GET

interface ProveidorApi {

    @GET("/api/proveedores")
    suspend fun getAll(): List<ProveidorDto>
}