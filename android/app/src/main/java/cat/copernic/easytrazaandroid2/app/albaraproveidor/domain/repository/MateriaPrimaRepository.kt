package cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.MateriaPrimaDto

interface MateriaPrimaRepository {
    suspend fun getAll(): List<MateriaPrimaDto>
}