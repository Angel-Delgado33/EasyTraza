package cat.copernic.easytrazaandroid2.app.lot.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cat.copernic.easytrazaandroid2.app.lot.domain.usecase.ChangeLotStateUseCase
import cat.copernic.easytrazaandroid2.app.lot.domain.usecase.GetLotsUseCase
import cat.copernic.easytrazaandroid2.app.lot.presentation.state.LotUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
/**
 * ViewModel encargado de gestionar la pantalla de listado y gestión de lotes.
 *
 * Se encarga de:
 * - Cargar los lotes desde el backend
 * - Gestionar el cambio de estado de los lotes
 * - Resolver conflictos mediante confirmación de forzado
 * - Aplicar filtros de búsqueda (código, materia, estado, fecha)
 * - Mantener el estado reactivo de la UI
 *
 * Actúa como intermediario entre la capa de dominio (UseCases)
 * y la interfaz de usuario, centralizando la lógica de presentación.
 */
class LotViewModel(
    private val getLots: GetLotsUseCase,
    private val changeState: ChangeLotStateUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(LotUiState())
    val state = _state.asStateFlow()

    private var pendingChange: Triple<Long, String, Boolean>? = null

    fun loadLots() {
        viewModelScope.launch {
            _state.value = _state.value.copy(loading = true, error = null)

            try {
                val data = getLots()

                _state.value = _state.value.copy(
                    lots = data,
                    filteredLots = data,
                    loading = false
                )

                applyFilters()

            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    loading = false,
                    error = null
                )
            }
        }
    }

    fun changeLotState(id: Long, newState: String, force: Boolean = false) {
        viewModelScope.launch {
            val response = changeState(id, newState, force)

            if (response.conflicto) {
                pendingChange = Triple(id, newState, true)
                _state.value = _state.value.copy(showConfirmDialog = true)
                return@launch
            }

            loadLots()
        }
    }

    fun confirmForceChange() {
        val pending = pendingChange ?: return

        viewModelScope.launch {
            changeLotState(pending.first, pending.second, true)
            pendingChange = null
            _state.value = _state.value.copy(showConfirmDialog = false)
        }
    }

    fun dismissConfirm() {
        pendingChange = null
        _state.value = _state.value.copy(showConfirmDialog = false)
    }

    // ================= FILTERS =================

    fun updateSearch(text: String) {
        _state.value = _state.value.copy(searchText = text)
        applyFilters()
    }

    fun updateEstado(estado: String?) {
        _state.value = _state.value.copy(selectedEstado = estado)
        applyFilters()
    }

    fun updateMateria(text: String) {
        _state.value = _state.value.copy(selectedMateria = text)
        applyFilters()
    }

    fun updateFechaEntrada(fecha: String) {
        _state.value = _state.value.copy(selectedFechaEntrada = fecha)
        applyFilters()
    }

    fun applyFilters() {

        val state = _state.value

        val filtered = state.lots.filter { lot ->

            val matchCodigo =
                state.searchText.isBlank() ||
                        lot.codigo.contains(state.searchText, true)

            val matchMateria =
                state.selectedMateria.isBlank() ||
                        lot.materia.contains(state.selectedMateria, true)

            val matchEstado =
                state.selectedEstado == null ||
                        lot.estado == state.selectedEstado

            val matchFecha =
                state.selectedFechaEntrada.isBlank() ||
                        lot.dataEntradaAlbara == state.selectedFechaEntrada

            matchCodigo && matchMateria && matchEstado && matchFecha
        }

        _state.value = state.copy(filteredLots = filtered)
    }
    fun clearFilters() {

        _state.value = _state.value.copy(
            searchText = "",
            selectedEstado = null,
            selectedMateria = "",
            selectedFechaEntrada = ""
        )

        applyFilters()
    }
}