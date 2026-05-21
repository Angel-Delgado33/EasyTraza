package cat.copernic.easytrazaandroid2.app.lot.presentation.state

import cat.copernic.easytrazaandroid2.app.lot.domain.model.Lot

data class LotUiState(
    val lots: List<Lot> = emptyList(),
    val loading: Boolean = false,
    val error: String? = null,
    val showConfirmDialog: Boolean = false
)