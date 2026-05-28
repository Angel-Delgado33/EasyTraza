package cat.copernic.easytrazaandroid2.app.albaraproveidor.data.remote



import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.MateriaPrimaDto
import retrofit2.http.GET

interface MateriaPrimaApi {

    @GET("/api/materias-primas")
    suspend fun getAll(): List<MateriaPrimaDto>
}