package cat.copernic.easytrazaandroid2.app.login.data.remote

import cat.copernic.easytrazaandroid2.app.login.data.dto.LoginRequest
import cat.copernic.easytrazaandroid2.app.login.data.dto.LoginResponse
import cat.copernic.easytrazaandroid2.app.login.data.dto.UserDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface AuthApi {

    @GET("/auth/users")
    suspend fun getUsers(): List<UserDto>



    @POST("/auth/mobile-login")
    suspend fun login(@Body request: Map<String, String>): LoginResponse
}