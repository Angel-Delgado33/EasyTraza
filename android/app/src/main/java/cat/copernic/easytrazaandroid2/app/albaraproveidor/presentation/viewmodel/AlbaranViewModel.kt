package cat.copernic.easytrazaandroid2.app.albaraproveidor.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.mapper.toDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.mapper.toDraft
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.model.AlbaranDraft
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.model.LotDraft
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.usecase.CreateAlbaranUseCase
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.usecase.GetMateriasUseCase
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.usecase.GetProveedoresUseCase
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.usecase.ParseAlbaranUseCase
import cat.copernic.easytrazaandroid2.app.albaraproveidor.presentation.state.AlbaranUiState

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File

/**
 * ViewModel principal del flujo de gestión de albaranes de proveedor.
 *
 * Se encarga de:
 * - Gestionar el estado de la pantalla de recepción de albaranes
 * - Coordinar la carga de datos (proveedores y materias primas)
 * - Procesar imágenes mediante OCR
 * - Gestionar la creación de albaranes
 * - Controlar la validación de datos introducidos por el usuario
 *
 * Actúa como puente entre la UI y la capa de dominio (UseCases),
 * manteniendo la lógica de presentación separada de la lógica de negocio.
 */
class AlbaranViewModel(
    private val parseUseCase: ParseAlbaranUseCase,
    private val createUseCase: CreateAlbaranUseCase,
    private val getProveedoresUseCase: GetProveedoresUseCase,
    private val getMateriasUseCase: GetMateriasUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(AlbaranUiState())
    val state = _state.asStateFlow()

    fun init (){
        cargarDatos()
    }

    // =========================
    // CARGA DROPDOWNS
    // =========================
    private fun cargarDatos() {
        viewModelScope.launch {
            runCatching {
                val proveedores = getProveedoresUseCase()
                val materias = getMateriasUseCase()

                println("🟢 PROVEEDORES SIZE = ${proveedores.size}")
                println("🟢 MATERIAS SIZE = ${materias.size}")

                println("🟢 PROVEEDORES = $proveedores")
                println("🟢 MATERIAS = $materias")

                _state.value = _state.value.copy(
                    proveedores = proveedores,
                    materias = materias
                )
            }.onFailure {
                println("🔴 ERROR CARGANDO DROPDOWNS: ${it.message}")
                it.printStackTrace()
            }
        }
    }

    // =========================
    // OCR
    // =========================
    fun onPhotoTaken(file: File) {
        viewModelScope.launch {

            _state.value = _state.value.copy(
                loading = true,
                error = null,
                success = false
            )

            runCatching {
                parseUseCase(file)
            }.onSuccess { dto ->
                _state.value = _state.value.copy(
                    loading = false,
                    draft = dto.toDraft()
                )
            }.onFailure {
                _state.value = _state.value.copy(
                    loading = false,
                    error = it.message
                )
            }
        }
    }

    // =========================
    // HEADER
    // =========================
    fun updateNumero(value: String) {
        _state.value = _state.value.copy(
            draft = _state.value.draft.copy(numeroAlbara = value)
        )
    }

    fun updateProveedor(id: Long?, nombre: String?) {
        _state.value = _state.value.copy(
            draft = _state.value.draft.copy(
                proveidorId = id,
                proveidorNom = nombre.orEmpty()
            )
        )
    }

    fun updateFecha(value: String) {
        _state.value = _state.value.copy(
            draft = _state.value.draft.copy(dataEntrada = value)
        )
    }

    // =========================
    // LOTES
    // =========================
    fun addLote() {
        val current = _state.value.draft

        val updated = current.lots.toMutableList().apply {
            add(LotDraft())
        }

        _state.value = _state.value.copy(
            draft = current.copy(lots = updated)
        )
    }

    fun updateLote(index: Int, update: (LotDraft) -> LotDraft) {
        val current = _state.value.draft

        val updated = current.lots.mapIndexed { i, lot ->
            if (i == index) update(lot) else lot
        }.toMutableList()

        _state.value = _state.value.copy(
            draft = current.copy(lots = updated)
        )
    }

    fun removeLote(index: Int) {
        val current = _state.value.draft

        val updated = current.lots.toMutableList().apply {
            removeAt(index)
        }

        _state.value = _state.value.copy(
            draft = current.copy(lots = updated)
        )
    }

    // =========================
// CONFIRMAR
// =========================
    fun confirmarRecepcion() {
        val draft = _state.value.draft

        // ================= VALIDACIONES =================
        val errores = mutableListOf<String>()

        if (draft.numeroAlbara.isBlank()) {
            errores.add("Falta el número de albarán")
        }

        if (draft.dataEntrada.isBlank()) {
            errores.add("Falta la fecha de entrada")
        }

        if (draft.proveidorId == null) {
            errores.add("Falta seleccionar proveedor")
        }

        if (draft.lots.isEmpty()) {
            errores.add("Debes añadir al menos un lote")
        }

        draft.lots.forEachIndexed { index, lot ->

            if (lot.codigo.isBlank()) {
                errores.add("Lote ${index + 1}: falta el código")
            }

            if (lot.materiaId == null) {
                errores.add("Lote ${index + 1}: falta la materia prima")
            }

            if (lot.cantidad.isBlank()) {
                errores.add("Lote ${index + 1}: falta la cantidad")
            }
        }

        if (errores.isNotEmpty()) {
            _state.value = _state.value.copy(
                error = errores.joinToString("\n"),
                success = false
            )
            return
        }

        viewModelScope.launch {

            _state.value = _state.value.copy(
                loading = true,
                error = null,
                success = false
            )

            runCatching {
                createUseCase(_state.value.draft.toDto())
            }.onSuccess {
                _state.value = _state.value.copy(
                    loading = false,
                    success = true,
                    error = null,
                    draft = AlbaranDraft()
                )
            }.onFailure {
                _state.value = _state.value.copy(
                    loading = false,
                    error = it.message ?: "Error desconocido",
                    success = false
                )
            }
        }
    }
}