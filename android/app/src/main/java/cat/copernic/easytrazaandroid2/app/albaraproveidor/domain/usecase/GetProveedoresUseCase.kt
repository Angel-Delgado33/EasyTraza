package cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.usecase

import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository.ProveidorRepository

class GetProveedoresUseCase(
    private val repo: ProveidorRepository
) {
    suspend operator fun invoke() = repo.getAll()
}