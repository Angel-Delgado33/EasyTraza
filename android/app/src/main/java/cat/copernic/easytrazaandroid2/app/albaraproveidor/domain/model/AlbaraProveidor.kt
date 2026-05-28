package cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.model

import cat.copernic.easytrazaandroid2.app.lot.domain.model.Lot

data class AlbaraProveidor(
    val id: Long?,
    val numero: String,
    val proveedor: String?,
    val lots: List<Lot>
)