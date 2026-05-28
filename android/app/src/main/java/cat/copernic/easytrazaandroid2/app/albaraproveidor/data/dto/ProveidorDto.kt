package cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto

data class ProveidorDto(
    val id: Long,
    val nombre: String,
    val documentoFiscal: String,
    val telefono: String?,
    val correo: String?,
    val direccion: String?,
    val observaciones: String?
)