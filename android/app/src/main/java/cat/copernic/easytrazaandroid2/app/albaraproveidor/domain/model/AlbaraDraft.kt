package cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.model

data class AlbaranDraft(
    var numeroAlbara: String = "",
    var dataEntrada: String = "",
    var proveidorId: Long? = null,
    var proveidorNom: String = "",
    var proveedorInput: String = "",
    var lots: MutableList<LotDraft> = mutableListOf()
)