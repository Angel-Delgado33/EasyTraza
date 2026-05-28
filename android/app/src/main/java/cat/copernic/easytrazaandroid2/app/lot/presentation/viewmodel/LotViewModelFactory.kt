package cat.copernic.easytrazaandroid2.app.lot.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import cat.copernic.easytrazaandroid2.app.lot.domain.usecase.ChangeLotStateUseCase
import cat.copernic.easytrazaandroid2.app.lot.domain.usecase.GetLotsUseCase
/**
 * Factory encargado de crear instancias de [LotViewModel] con sus dependencias.
 *
 * Permite inyectar manualmente los casos de uso necesarios sin utilizar
 * frameworks de inyección de dependencias, manteniendo el control explícito
 * de la creación del ViewModel.
 */
class LotViewModelFactory(
    private val getLotsUseCase: GetLotsUseCase,
    private val changeLotStateUseCase: ChangeLotStateUseCase
) : ViewModelProvider.Factory {
    /**
     * Crea una instancia del ViewModel solicitado.
     *
     * @throws IllegalArgumentException si la clase no corresponde a [LotViewModel].
     */
    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        if (modelClass.isAssignableFrom(LotViewModel::class.java)) {
            return LotViewModel(
                getLotsUseCase,
                changeLotStateUseCase
            ) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}