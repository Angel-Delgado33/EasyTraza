package cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.usecase

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.repository.AlbaranRepositoryImpl
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository.AlbaranRepository
import java.io.File

class ParseAlbaranUseCase(
    private val repo: AlbaranRepository
) {
    suspend operator fun invoke(file: File) =
        repo.parseAlbaran(file)
}