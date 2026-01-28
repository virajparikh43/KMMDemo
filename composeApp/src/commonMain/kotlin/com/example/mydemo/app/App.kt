package com.example.app

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import com.example.mydemo.app.auth.AuthViewModel
import com.example.mydemo.app.data.SessionStore
import com.example.mydemo.app.navigation.Navigator
import com.example.mydemo.app.navigation.Screen
import com.example.mydemo.app.screens.HomeScreen
import com.example.mydemo.app.screens.LoginScreen
import com.example.mydemo.app.screens.SplashScreen
import org.koin.compose.koinInject

@Composable
fun App() {
    MaterialTheme {
        val sessionStore: SessionStore = koinInject()
        val authVm: AuthViewModel = koinInject()

        // Simple navigation
        val navigator = remember { Navigator(Screen.Splash) }

        when (navigator.current) {
            Screen.Splash -> SplashScreen(
                isLoggedIn = sessionStore.isLoggedIn(),
                onDone = { loggedIn ->
                    navigator.replace(if (loggedIn) Screen.Home else Screen.Login)
                }
            )

            Screen.Login -> LoginScreen(
                vm = authVm,
                onLoggedIn = { navigator.replace(Screen.Home) }
            )

            Screen.Home -> HomeScreen(
                email = authVm.email,
                onLogout = {
                    authVm.logout()
                    navigator.replace(Screen.Login)
                }
            )
        }
    }
}
