package cat.copernic.easytrazaandroid2.app.lot.presentation.state

import cat.copernic.easytrazaandroid2.app.lot.domain.model.Lot

data class LotUiState(

    val lots: List<Lot> = emptyList(),
    val filteredLots: List<Lot> = emptyList(),

    val loading: Boolean = false,
    val error: String? = null,

    val searchText: String = "",
    val selectedEstado: String? = null,
    val selectedMateria: String = "",
    val selectedFechaEntrada: String = "",

    val showConfirmDialog: Boolean = false
)