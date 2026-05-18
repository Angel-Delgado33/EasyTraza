package cat.copernic.easytrazaandroid2.app.settings.data

import cat.copernic.easytrazaandroid2.app.data.remote.RetrofitFactory
import cat.copernic.easytrazaandroid2.app.login.data.repository.AuthRepositoryImpl
import cat.copernic.easytrazaandroid2.app.login.domain.repository.AuthRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

class RepositoryProvider(
    private val ipPreferences: IpPreferences
) {

    suspend fun authRepository(): AuthRepository {
        val ip = ipPreferences.ipFlow.first()
        val api = RetrofitFactory.create(ip)
        return AuthRepositoryImpl(api)
    }
}