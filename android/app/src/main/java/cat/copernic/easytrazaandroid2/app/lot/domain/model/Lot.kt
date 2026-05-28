package cat.copernic.easytrazaandroid2.app.lot.domain.model

data class Lot(
    val id: Long,
    val codigo: String,
    val materia: String,
    val cantidad: String,
    val caducidad: String?,
    val estado: String,
    val albaraId: Long?,
    val dataEntradaAlbara: String?
)