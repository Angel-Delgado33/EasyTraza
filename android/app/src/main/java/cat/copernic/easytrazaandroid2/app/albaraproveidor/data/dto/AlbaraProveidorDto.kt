package cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto

import cat.copernic.easytrazaandroid2.app.lot.data.dto.LotDto

data class AlbaraProveidorDto(
    val id: Long? = null,
    val numeroAlbara: String,
    val dataEntrada: String?,
    val proveidorId: Long?,
    val proveidorNom: String?,
    val lots: List<AlbaranLotDto> = emptyList(),
    val creatPerId: Long?,
    val creatPerNom: String?
)