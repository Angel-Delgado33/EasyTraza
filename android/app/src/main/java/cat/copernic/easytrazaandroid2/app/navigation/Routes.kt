package cat.copernic.easytrazaandroid2.app.navigation



sealed class Routes(val route: String) {
    object Login : Routes("login")
    object Home : Routes("home")
    object Lots : Routes("lots")
}