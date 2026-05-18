package cat.copernic.easytrazaandroid2.app.settings.data

import kotlinx.coroutines.flow.Flow

class GetIpUseCase(private val repo: IpPreferences) {
    operator fun invoke(): Flow<String> = repo.ipFlow
}
