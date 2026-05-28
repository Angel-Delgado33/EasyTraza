package cat.copernic.easytrazaandroid2.app.login.data.remote

import cat.copernic.easytrazaandroid2.app.login.data.dto.LoginResponse
import cat.copernic.easytrazaandroid2.app.login.data.dto.UserDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
/**
 * API de autenticación encargada de gestionar las operaciones relacionadas con usuarios.
 *
 * Define los endpoints utilizados para el inicio de sesión y la obtención de usuarios
 * desde el backend.
 */
interface AuthApi {
    /**
     * Obtiene la lista de usuarios registrados en el sistema.
     *
     * @return Lista de [UserDto] provenientes del backend.
     */
    @GET("/auth/users")
    suspend fun getUsers(): List<UserDto>


    /**
     * Realiza el login de un usuario desde la aplicación móvil.
     *
     * Envía las credenciales al backend y devuelve un token de autenticación
     * junto con la información del usuario si las credenciales son válidas.
     *
     * @param request Mapa con las credenciales del usuario (email, password, etc.).
     * @return Respuesta de login con token y datos del usuario.
     */
    @POST("/auth/mobile-login")
    suspend fun login(@Body request: Map<String, String>): LoginResponse
}