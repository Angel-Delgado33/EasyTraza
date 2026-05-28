package cat.copernic.easytrazaandroid2.app.lot.data.mapper



import cat.copernic.easytrazaandroid2.app.lot.data.dto.LotDto
import cat.copernic.easytrazaandroid2.app.lot.domain.model.Lot
/**
 * Convierte un [LotDto] recibido desde la API en un modelo de dominio [Lot].
 *
 * Este mapper se encarga de transformar los datos de la capa de datos
 * al formato utilizado en la capa de dominio y presentación, adaptando
 * los campos del backend a la estructura interna de la aplicación.
 */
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