package cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.AlbaraProveidorDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.model.AlbaraProveidor
import java.io.File
/**
 * Contrato del repositorio de albaranes dentro de la capa de dominio.
 *
 * Define las operaciones principales relacionadas con la gestión de albaranes,
 * incluyendo el parseo de imágenes mediante OCR y la creación de nuevos albaranes
 * en el sistema.
 *
 * Esta interfaz permite desacoplar la lógica de negocio de la implementación concreta
 * (API, base de datos, etc.).
 */
interface AlbaranRepository {
    /**
     * Procesa una imagen de albarán y la convierte en un DTO estructurado.
     *
     * @param file Archivo de imagen del albarán a analizar.
     * @return [AlbaraProveidorDto] con los datos extraídos del documento.
     */
    suspend fun parseAlbaran(file: File): AlbaraProveidorDto

    /**
     * Crea un nuevo albarán en el sistema a partir de un DTO.
     *
     * @param dto Datos del albarán a persistir en el backend.
     */
    suspend fun crearAlbaran(dto: AlbaraProveidorDto)
}