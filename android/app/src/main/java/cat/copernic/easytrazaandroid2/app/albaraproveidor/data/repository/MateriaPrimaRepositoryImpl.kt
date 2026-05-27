package cat.copernic.easytrazaandroid2.app.albaraproveidor.data.repository

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.MateriaPrimaDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.remote.MateriaPrimaApi
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository.MateriaPrimaRepository

class MateriaPrimaRepositoryImpl(
    private val api: MateriaPrimaApi
) : MateriaPrimaRepository {

    override suspend fun getAll(): List<MateriaPrimaDto> {
        return api.getAll()
    }
}