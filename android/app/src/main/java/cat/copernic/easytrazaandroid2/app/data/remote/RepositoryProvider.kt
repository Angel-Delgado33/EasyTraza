package cat.copernic.easytrazaandroid2.app.data.remote

import cat.copernic.easytrazaandroid2.app.login.data.remote.AuthApi
import cat.copernic.easytrazaandroid2.app.login.data.repository.AuthRepositoryImpl
import cat.copernic.easytrazaandroid2.app.login.domain.repository.AuthRepository

import cat.copernic.easytrazaandroid2.app.lot.data.remote.LotApi
import cat.copernic.easytrazaandroid2.app.lot.data.repository.LotRepositoryImpl
import cat.copernic.easytrazaandroid2.app.lot.domain.repository.LotRepository

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.remote.AlbaranApi
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.remote.ProveidorApi
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.remote.MateriaPrimaApi

import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.repository.AlbaranRepositoryImpl
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.repository.ProveidorRepositoryImpl
import cat.copernic.easytrazaandroid2.app.albaraproveidor.data.repository.MateriaPrimaRepositoryImpl

import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository.AlbaranRepository
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository.ProveidorRepository
import cat.copernic.easytrazaandroid2.app.albaraproveidor.domain.repository.MateriaPrimaRepository

import cat.copernic.easytrazaandroid2.app.settings.data.IpPreferences
import cat.copernic.easytrazaandroid2.app.data.remote.SessionManager

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
/**
 * Proveedor central de dependencias de la aplicación.
 *
 * Esta clase actúa como un contenedor manual de inyección de dependencias,
 * encargándose de crear y proporcionar instancias de APIs y repositorios
 * utilizados en toda la aplicación.
 *
 * Gestiona la configuración del cliente Retrofit en base a la IP almacenada
 * en preferencias y centraliza la creación de todas las capas de datos.
 *
 * Permite desacoplar la creación de dependencias de las capas superiores
 * (ViewModels / UseCases), facilitando el mantenimiento y escalabilidad.
 */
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

    // ================= APIs =================

    private val authApi by lazy {
        retrofit.create(AuthApi::class.java)
    }

    private val lotApi by lazy {
        retrofit.create(LotApi::class.java)
    }

    private val albaranApi by lazy {
        retrofit.create(AlbaranApi::class.java)
    }

    private val proveidorApi by lazy {
        retrofit.create(ProveidorApi::class.java)
    }

    private val materiaPrimaApi by lazy {
        retrofit.create(MateriaPrimaApi::class.java)
    }

    // ================= REPOSITORIES =================

    val authRepository: AuthRepository by lazy {
        AuthRepositoryImpl(authApi)
    }

    val lotRepository: LotRepository by lazy {
        LotRepositoryImpl(lotApi)
    }

    val albaranRepository: AlbaranRepository by lazy {
        AlbaranRepositoryImpl(albaranApi)
    }

    val proveidorRepository: ProveidorRepository by lazy {
        ProveidorRepositoryImpl(proveidorApi)
    }

    val materiaPrimaRepository: MateriaPrimaRepository by lazy {
        MateriaPrimaRepositoryImpl(materiaPrimaApi)
    }
}