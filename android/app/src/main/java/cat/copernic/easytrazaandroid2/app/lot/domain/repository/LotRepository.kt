package cat.copernic.easytrazaandroid2.app.lot.domain.repository

import cat.copernic.easytrazaandroid2.app.lot.domain.model.ChangeStateResponse
import cat.copernic.easytrazaandroid2.app.lot.domain.model.Lot

interface LotRepository {
    suspend fun getLots(): List<Lot>
    suspend fun changeState(id: Long, state: String, force: Boolean): ChangeStateResponse
}