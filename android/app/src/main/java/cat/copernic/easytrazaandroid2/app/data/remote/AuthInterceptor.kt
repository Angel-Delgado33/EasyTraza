package cat.copernic.easytrazaandroid2.app.data.remote

import okhttp3.Interceptor
import okhttp3.Response

/**
 * Interceptor encargado de añadir el token de autenticación a las peticiones HTTP.
 *
 * Intercepta cada request realizada con OkHttp y, si existe un token disponible,
 * lo añade en la cabecera Authorization usando el esquema Bearer.
 *
 * Esto permite mantener la autenticación centralizada sin necesidad de añadir
 * el token manualmente en cada llamada a la API.
 */
class AuthInterceptor(
    private val tokenProvider: () -> String?
) : Interceptor {
    /**
     * Intercepta la petición HTTP y añade el token de autenticación si existe.
     *
     * @param chain Cadena de ejecución del interceptor.
     * @return Respuesta HTTP tras añadir (o no) la cabecera Authorization.
     */
    override fun intercept(chain: Interceptor.Chain): Response {
        println("TOKEN ENVIADO: ${tokenProvider()}")
        val token = tokenProvider()

        val request = if (token != null) {
            chain.request().newBuilder()
                .addHeader("Authorization", "Bearer $token")
                .build()
        } else {
            chain.request()
        }

        return chain.proceed(request)
    }

}