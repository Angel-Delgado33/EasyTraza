package cat.copernic.easytrazaandroid2.app.data.remote


import cat.copernic.easytrazaandroid2.app.login.data.remote.AuthApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitFactory {

    fun create(baseUrl: String): AuthApi {

        return Retrofit.Builder()
            .baseUrl("http://$baseUrl/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AuthApi::class.java)
    }
}