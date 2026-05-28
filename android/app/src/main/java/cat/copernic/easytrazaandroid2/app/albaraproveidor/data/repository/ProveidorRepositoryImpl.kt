package cat.copernic.easytrazaandroid2.app.albaraproveidor.data.repository

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.ProveidorDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.remote.ProveidorApi
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository.ProveidorRepository

class ProveidorRepositoryImpl(
    private val api: ProveidorApi
) : ProveidorRepository {

    override suspend fun getAll(): List<ProveidorDto> {
        return api.getAll()
    }
}