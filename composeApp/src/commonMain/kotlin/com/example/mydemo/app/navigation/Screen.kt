package com.example.mydemo.app.navigation

sealed class Screen {
    data object Splash : Screen()
    data object Login : Screen()
    data object Home : Screen()
}
