package cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.usecase

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.AlbaraProveidorDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.repository.AlbaranRepositoryImpl
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository.AlbaranRepository

class CreateAlbaranUseCase(
    private val repo: AlbaranRepository
){
    suspend operator fun invoke(dto: AlbaraProveidorDto) =
        repo.crearAlbaran(dto)
}