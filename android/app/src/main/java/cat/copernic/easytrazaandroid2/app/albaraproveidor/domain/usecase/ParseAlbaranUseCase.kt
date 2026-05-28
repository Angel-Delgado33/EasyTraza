package cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.usecase


import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository.AlbaranRepository
import java.io.File
/**
 * Caso de uso encargado de procesar un albarán a partir de una imagen.
 *
 * Utiliza el repositorio para enviar el archivo al backend, donde se realiza
 * el procesamiento OCR y se devuelve un DTO con la información extraída del documento.
 */
class ParseAlbaranUseCase(
    private val repo: AlbaranRepository
) {
    /**
     * Ejecuta el caso de uso para analizar un albarán en formato imagen.
     *
     * @param file Archivo de imagen del albarán a procesar.
     * @return DTO con los datos extraídos del albarán.
     */
    suspend operator fun invoke(file: File) =
        repo.parseAlbaran(file)
}