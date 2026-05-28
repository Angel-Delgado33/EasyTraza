package cat.copernic.easytrazaandroid2.app.albaraproveidor.data.mapper

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.AlbaraProveidorDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.AlbaranLotDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.model.AlbaranDraft
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.model.LotDraft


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