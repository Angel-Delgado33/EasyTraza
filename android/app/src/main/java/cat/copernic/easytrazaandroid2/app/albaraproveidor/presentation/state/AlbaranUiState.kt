package cat.copernic.easytrazaandroid2.app.albaraproveidor.presentation.state

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.AlbaraProveidorDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.MateriaPrimaDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.ProveidorDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.model.AlbaranDraft
import java.io.File



data class AlbaranUiState(
    val draft: AlbaranDraft = AlbaranDraft(),
    val proveedores: List<ProveidorDto> = emptyList(),
    val materias: List<MateriaPrimaDto> = emptyList(),
    val loading: Boolean = false,
    val error: String? = null,
    val success: Boolean = false,
    val ocrRaw: AlbaraProveidorDto? = null
)