package cat.copernic.easytrazaandroid2.app.settings.data

import kotlinx.coroutines.flow.Flow
/**
 * Caso de uso encargado de obtener la IP del servidor configurada por el usuario.
 *
 * Expone un flujo reactivo que permite observar cambios en la IP en tiempo real,
 * facilitando la actualización dinámica de la configuración de red de la aplicación.
 */
class GetIpUseCase(private val repo: IpPreferences) {
    /**
     * Devuelve un flujo con la IP actual del servidor.
     *
     * @return [Flow] que emite la IP configurada.
     */
    operator fun invoke(): Flow<String> = repo.ipFlow
}
