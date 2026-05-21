package cat.copernic.easytrazaandroid2.app.lot.domain.usecase

import cat.copernic.easytrazaandroid2.app.lot.domain.repository.LotRepository

class ChangeLotStateUseCase(private val repo: LotRepository) {
    suspend operator fun invoke(id: Long, state: String, force: Boolean) =
        repo.changeState(id, state, force)
}