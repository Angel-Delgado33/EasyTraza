package cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.usecase

import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository.MateriaPrimaRepository

class GetMateriasUseCase(
    private val repo: MateriaPrimaRepository
) {
    suspend operator fun invoke() = repo.getAll()
}