sealed class Screen(val route: String) {
  data object Login : Screen("login")
  data object Home : Screen("home/{email}") {

    fun createRoute(email: String): String {
      return "home/$email"
    }
  }
}
