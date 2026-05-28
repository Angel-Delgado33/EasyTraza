package cat.copernic.easytrazaandroid2.app.settings.data
/**
 * Caso de uso encargado de guardar la IP del servidor en la configuración local.
 *
 * Permite actualizar dinámicamente la dirección del backend utilizada por la aplicación,
 * persistiendo el valor mediante el repositorio de preferencias.
 */
class SetIpUseCase(private val repo: IpPreferences) {
    /**
     * Guarda la IP proporcionada por el usuario.
     *
     * @param ip Dirección IP del servidor a almacenar.
     */
    suspend operator fun invoke(ip: String) = repo.saveIp(ip)
}