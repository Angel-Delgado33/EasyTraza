package cat.copernic.easytrazaandroid2.app.lot.data.repository

import cat.copernic.easytrazaandroid2.app.lot.data.remote.LotApi
import cat.copernic.easytrazaandroid2.app.lot.data.mapper.toDomain
import cat.copernic.easytrazaandroid2.app.lot.domain.model.ChangeStateResponse
import cat.copernic.easytrazaandroid2.app.lot.domain.model.Lot
import cat.copernic.easytrazaandroid2.app.lot.domain.repository.LotRepository

class LotRepositoryImpl(
    private val api: LotApi
) : LotRepository {

    override suspend fun getLots(): List<Lot> {
        return api.getLots()
            .map { it.toDomain() }
    }

    override suspend fun changeState(
        id: Long,
        state: String,
        force: Boolean
    ): ChangeStateResponse {
        return api.changeState(id, state, force)
    }
}