package cat.copernic.easytrazaandroid2.app.navigation


/**
 * Define las rutas de navegación utilizadas en la aplicación.
 *
 * Centraliza los destinos de navegación para evitar strings hardcodeados
 * y facilitar el mantenimiento del flujo entre pantallas.
 */
sealed class Routes(val route: String) {
    object Login : Routes("login")
    object Home : Routes("home")
    object Lots : Routes("lots")
}