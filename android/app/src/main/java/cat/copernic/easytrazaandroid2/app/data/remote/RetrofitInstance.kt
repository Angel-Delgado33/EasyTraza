package cat.copernic.easytrazaandroid2.app.data.remote

import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
/**
 * Fábrica encargada de crear la instancia de Retrofit utilizada en la aplicación.
 *
 * Centraliza la configuración del cliente HTTP, incluyendo:
 * - Interceptores de autenticación
 * - Validación y construcción segura de la URL base
 * - Conversión de respuestas JSON mediante Gson
 *
 * Permite crear dinámicamente el cliente en función de la IP configurada
 * por el usuario, asegurando una conexión flexible con el backend.
 */
object RetrofitFactory {

    private const val DEFAULT_URL = "http://10.0.2.2:8080/"
    /**
     * Crea una instancia configurada de Retrofit.
     *
     * @param baseUrl URL base proporcionada por el usuario o configuración.
     * @param tokenProvider Función que proporciona el token de autenticación actual.
     * @return Instancia de [Retrofit] lista para realizar peticiones HTTP.
     */
    fun create(
        baseUrl: String,
        tokenProvider: () -> String?
    ): Retrofit {

        val client = OkHttpClient.Builder()
            .addInterceptor(AuthInterceptor {
                SessionManager.token
            })
            .build()

        val finalUrl = buildSafeUrl(baseUrl)

        return Retrofit.Builder()
            .baseUrl(finalUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    /**
     * Construye una URL segura válida para Retrofit a partir de una entrada de usuario.
     *
     * Realiza limpieza del string, validación de host y puerto, y verifica
     * que la URL resultante sea válida según HttpUrl.
     *
     * Si la entrada no es válida, devuelve una URL por defecto.
     *
     * @param input URL introducida por el usuario.
     * @return URL válida lista para usar en Retrofit.
     */
    private fun buildSafeUrl(input: String): String {

        return try {

            val clean = input
                .trim()
                .removePrefix("http://")
                .removePrefix("https://")
                .removeSuffix("/")

            val parts = clean.split(":")

            val host = parts.getOrNull(0)
                ?.takeIf { it.isNotBlank() }
                ?: return DEFAULT_URL

            val port = parts.getOrNull(1)
                ?.toIntOrNull()
                ?.takeIf { it in 1..65535 }
                ?: return DEFAULT_URL

            val url = "http://$host:$port/"

            // validación extra real de URL
            return url.toHttpUrlOrNull()?.toString() ?: DEFAULT_URL

        } catch (e: Exception) {
            DEFAULT_URL
        }
    }
}