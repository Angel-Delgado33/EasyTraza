package cat.copernic.easytrazaandroid2.app.lot.domain.usecase

import cat.copernic.easytrazaandroid2.app.lot.domain.repository.LotRepository

class GetLotsUseCase(private val repo: LotRepository) {
    suspend operator fun invoke() = repo.getLots()
}