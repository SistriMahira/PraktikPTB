package com.example.shoppinglist.navigation

sealed class NavRoutes(val route: String) {
    object Home : NavRoutes("home")
    object Profile : NavRoutes("profile")
    object Setting : NavRoutes("setting")
}
