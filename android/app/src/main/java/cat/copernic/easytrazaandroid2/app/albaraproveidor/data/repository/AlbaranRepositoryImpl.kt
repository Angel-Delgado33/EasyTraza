package cat.copernic.easytrazaandroid2.app.albaraproveidor.data.repository

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.AlbaraProveidorDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.remote.AlbaranApi
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository.AlbaranRepository
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

/**
 * Implementación del repositorio de albaranes que actúa como capa intermedia entre el dominio
 * y la API remota.
 *
 * Se encarga de gestionar las operaciones relacionadas con albaranes, incluyendo el envío de
 * imágenes para su análisis (OCR) y la creación de nuevos albaranes en el backend.
 */
class AlbaranRepositoryImpl(
    private val api: AlbaranApi
) : AlbaranRepository {

    /**
     * Envía una imagen de albarán al backend para su procesamiento mediante OCR.
     *
     * Convierte el archivo en un multipart/form-data y lo envía a la API,
     * que devuelve un [AlbaraProveidorDto] con los datos extraídos.
     *
     * @param file Imagen del albarán a procesar.
     * @return DTO con los datos del albarán parseado.
     */
    override suspend fun parseAlbaran(file: File): AlbaraProveidorDto {
        val request = file.asRequestBody("image/*".toMediaType())
        val part = MultipartBody.Part.createFormData("file", file.name, request)
        return api.parseAlbaran(part)
    }
    /**
     * Crea un nuevo albarán en el sistema enviando el DTO al backend.
     *
     * @param dto Datos del albarán a crear.
     */
    override suspend fun crearAlbaran(dto: AlbaraProveidorDto) {
        api.crearAlbaran(dto)
    }
}