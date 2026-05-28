package cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.model

data class LotDraft(
    val id: Long? = null,
    val codigo: String = "",
    val materiaId: Long? = null,
    val materiaNom: String = "",
    val cantidad: String = "",
    val caducidad: String? = null,
    val estado: String = ""
)