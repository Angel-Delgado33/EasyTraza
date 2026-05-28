package cat.copernic.easytrazaandroid2.app.lot.data.dto

data class LotDto(
    val loteId: Long,
    val loteCodigo: String,
    val materiaPrimaNombre: String,
    val quantitat: String,
    val dataConsumPreferent: String?,
    val estat: String,
    val albaraId: Long?,
    val dataEntradaAlbara: String?
)