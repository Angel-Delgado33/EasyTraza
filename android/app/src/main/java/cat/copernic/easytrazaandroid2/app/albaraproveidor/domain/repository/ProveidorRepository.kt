package cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.ProveidorDto

interface ProveidorRepository {
    suspend fun getAll(): List<ProveidorDto>
}