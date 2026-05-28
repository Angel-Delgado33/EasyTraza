package cat.copernic.easytrazaandroid2.app.albaraproveidor.data.mapper

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.AlbaraProveidorDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.AlbaranLotDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.model.AlbaranDraft
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.model.LotDraft

/**
 * Mapper que convierte un [AlbaranDraft] del dominio a un [AlbaraProveidorDto] listo para ser enviado a la API.
 *
 * Se encarga de transformar los datos de la capa de dominio (draft editable en la app)
 * al formato requerido por el backend, adaptando campos vacíos a null cuando es necesario
 * y convirtiendo la lista de lotes al DTO correspondiente.
 */
// =========================
// DRAFT -> DTO (guardar)
// =========================
fun AlbaranDraft.toDto(): AlbaraProveidorDto {
    return AlbaraProveidorDto(
        numeroAlbara = numeroAlbara,
        dataEntrada = dataEntrada.ifBlank { null },
        proveidorId = proveidorId,
        proveidorNom = proveidorNom.ifBlank { null },
        lots = lots.map {
            AlbaranLotDto(
                id = it.id,
                loteCodigo = it.codigo,
                materiaPrimaId = it.materiaId,
                materiaPrimaNom = it.materiaNom.ifBlank { null },
                quantitat = it.cantidad,
                caducidad = it.caducidad,
                estado = it.estado.ifBlank { null } ?: ""
            )
        },
        creatPerId = null,
        creatPerNom = null
    )
}
/**
 * Convierte un [AlbaraProveidorDto] recibido desde la API a un [AlbaranDraft]
 * utilizado en la capa de dominio para edición y procesamiento en la aplicación.
 *
 * Este mapper normaliza valores nulos sustituyéndolos por cadenas vacías y transforma
 * la lista de lotes DTO en objetos [LotDraft] mutables para su manipulación en UI.
 *//**
 * Convierte un [AlbaraProveidorDto] recibido desde la API a un [AlbaranDraft]
 * utilizado en la capa de dominio para edición y procesamiento en la aplicación.
 *
 * Este mapper normaliza valores nulos sustituyéndolos por cadenas vacías y transforma
 * la lista de lotes DTO en objetos [LotDraft] mutables para su manipulación en UI.
 */
// =========================
// DTO -> DRAFT (OCR / edición)
// =========================
fun AlbaraProveidorDto.toDraft(): AlbaranDraft {
    return AlbaranDraft(
        numeroAlbara = numeroAlbara ?: "",
        dataEntrada = dataEntrada ?: "",
        proveidorId = proveidorId,
        proveidorNom = proveidorNom ?: "",
        lots = lots.map {
            LotDraft(
                id = it.id,
                codigo = it.loteCodigo ?: "",
                materiaId = it.materiaPrimaId,
                materiaNom = it.materiaPrimaNom ?: "",
                cantidad = it.quantitat ?: "",
                caducidad = it.caducidad,
                estado = it.estado ?: ""
            )
        }.toMutableList()
    )
}