package cat.copernic.easytrazaandroid2.app.albaraproveidor.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.usecase.CreateAlbaranUseCase
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.usecase.GetMateriasUseCase
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.usecase.GetProveedoresUseCase
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.usecase.ParseAlbaranUseCase
/**
 * Factory encargado de crear instancias de [AlbaranViewModel] con sus dependencias.
 *
 * Permite inyectar los casos de uso necesarios en el ViewModel sin depender
 * de frameworks de inyección de dependencias, facilitando la separación de capas
 * y el testing.
 */
class AlbaranViewModelFactory(
    private val parseUseCase: ParseAlbaranUseCase,
    private val createUseCase: CreateAlbaranUseCase,
    private val getProveedoresUseCase: GetProveedoresUseCase,
    private val getMateriasUseCase: GetMateriasUseCase
) : ViewModelProvider.Factory {
    /**
     * Crea una instancia del ViewModel solicitado.
     *
     * @throws IllegalArgumentException si la clase solicitada no es soportada.
     */
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AlbaranViewModel::class.java)) {
            return AlbaranViewModel(
                parseUseCase,
                createUseCase,
                getProveedoresUseCase,
                getMateriasUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}