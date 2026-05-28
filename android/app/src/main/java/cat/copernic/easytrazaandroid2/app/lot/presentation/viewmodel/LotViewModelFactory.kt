package cat.copernic.easytrazaandroid2.app.lot.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import cat.copernic.easytrazaandroid2.app.lot.domain.usecase.ChangeLotStateUseCase
import cat.copernic.easytrazaandroid2.app.lot.domain.usecase.GetLotsUseCase

class LotViewModelFactory(
    private val getLotsUseCase: GetLotsUseCase,
    private val changeLotStateUseCase: ChangeLotStateUseCase
) : ViewModelProvider.Factory {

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