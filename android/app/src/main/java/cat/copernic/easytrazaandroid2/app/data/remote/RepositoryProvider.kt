package cat.copernic.easytrazaandroid2.app.data.remote

import cat.copernic.easytrazaandroid2.app.login.data.remote.AuthApi
import cat.copernic.easytrazaandroid2.app.login.data.repository.AuthRepositoryImpl
import cat.copernic.easytrazaandroid2.app.login.domain.repository.AuthRepository
import cat.copernic.easytrazaandroid2.app.lot.data.remote.LotApi
import cat.copernic.easytrazaandroid2.app.lot.data.repository.LotRepositoryImpl
import cat.copernic.easytrazaandroid2.app.lot.domain.repository.LotRepository
import cat.copernic.easytrazaandroid2.app.settings.data.IpPreferences
import cat.copernic.easytrazaandroid2.app.data.remote.SessionManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

class RepositoryProvider(
    private val ipPreferences: IpPreferences
) {

    private val retrofit by lazy {
        val ip = runBlocking { ipPreferences.ipFlow.first() }

        RetrofitFactory.create(
            baseUrl = ip,
            tokenProvider = { SessionManager.token }
        )
    }

    private val authApi by lazy {
        retrofit.create(AuthApi::class.java)
    }

    private val lotApi by lazy {
        retrofit.create(LotApi::class.java)
    }

    val authRepository: AuthRepository by lazy {
        AuthRepositoryImpl(authApi)
    }

    val lotRepository: LotRepository by lazy {
        LotRepositoryImpl(lotApi)
    }
}