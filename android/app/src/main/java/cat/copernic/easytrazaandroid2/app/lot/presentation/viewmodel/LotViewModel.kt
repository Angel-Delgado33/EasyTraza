package cat.copernic.easytrazaandroid2.app.lot.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cat.copernic.easytrazaandroid2.app.lot.domain.usecase.ChangeLotStateUseCase
import cat.copernic.easytrazaandroid2.app.lot.domain.usecase.GetLotsUseCase
import cat.copernic.easytrazaandroid2.app.lot.presentation.state.LotUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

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
                    loading = false
                )

            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    loading = false,
                    error = e.message ?: "Error"
                )
            }
        }
    }

    fun changeLotState(id: Long, newState: String, force: Boolean = false) {
        viewModelScope.launch {
            try {

                val response = changeState(id, newState, force)

                if (response.conflicto) {

                    pendingChange = Triple(id, newState, true)

                    _state.value = _state.value.copy(
                        showConfirmDialog = true,
                        error = response.mensaje
                    )
                    return@launch
                }

                loadLots()

            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    error = "Error cambiando estado"
                )
            }
        }
    }

    fun confirmForceChange() {
        val pending = pendingChange ?: return

        viewModelScope.launch {
            changeLotState(
                id = pending.first,
                newState = pending.second,
                force = true
            )

            pendingChange = null
            _state.value = _state.value.copy(showConfirmDialog = false)
        }
    }

    fun dismissConfirm() {
        pendingChange = null
        _state.value = _state.value.copy(showConfirmDialog = false)
    }
}