package cat.copernic.easytrazaandroid2.app.albaraproveidor.data.repository

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.AlbaraProveidorDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.remote.AlbaranApi
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository.AlbaranRepository
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

class AlbaranRepositoryImpl(
    private val api: AlbaranApi
) : AlbaranRepository {

    override suspend fun parseAlbaran(file: File): AlbaraProveidorDto {
        val request = file.asRequestBody("image/*".toMediaType())
        val part = MultipartBody.Part.createFormData("file", file.name, request)
        return api.parseAlbaran(part)
    }

    override suspend fun crearAlbaran(dto: AlbaraProveidorDto) {
        api.crearAlbaran(dto)
    }
}