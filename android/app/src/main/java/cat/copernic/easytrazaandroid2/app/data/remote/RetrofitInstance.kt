package cat.copernic.easytrazaandroid2.app.data.remote

import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitFactory {

    private const val DEFAULT_URL = "http://10.0.2.2:8080/"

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