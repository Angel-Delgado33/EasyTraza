package cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.dto.AlbaraProveidorDto
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.model.AlbaraProveidor
import java.io.File

interface AlbaranRepository {
    suspend fun parseAlbaran(file: File): AlbaraProveidorDto
    suspend fun crearAlbaran(dto: AlbaraProveidorDto)
}