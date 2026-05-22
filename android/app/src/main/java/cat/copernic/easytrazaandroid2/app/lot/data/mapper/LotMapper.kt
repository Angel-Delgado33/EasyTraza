package cat.copernic.easytrazaandroid2.app.lot.data.mapper



import cat.copernic.easytrazaandroid2.app.lot.data.dto.LotDto
import cat.copernic.easytrazaandroid2.app.lot.domain.model.Lot

fun LotDto.toDomain(): Lot {
    return Lot(
        id = loteId,
        codigo = loteCodigo,
        materia = materiaPrimaNombre,
        cantidad = quantitat,
        caducidad = dataConsumPreferent,
        estado = estat,
        albaraId = albaraId,
        dataEntradaAlbara = dataEntradaAlbara
    )
}