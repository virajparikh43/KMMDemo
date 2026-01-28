package com.example.mydemo.app.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.mydemo.app.data.SessionStore
import com.example.mydemo.app.domain.usecase.LoginUseCase
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.ServerResponseException

class AuthViewModel(
    private val store: SessionStore,
    private val loginUseCase: LoginUseCase
) {
    var email by mutableStateOf(store.getSavedEmail())
        private set

    var password by mutableStateOf("")
        private set

    var loading by mutableStateOf(false)
        private set

    var error by mutableStateOf<String?>(null)
        private set

    fun onEmailChange(v: String) {
        email = v
        store.setSavedEmail(v)
    }

    fun onPasswordChange(v: String) {
        password = v
    }

    suspend fun login(): Boolean {
        loading = true
        error = null
        try {
            if (email.isBlank() || password.length < 4) {
                error = "Enter a valid email and password (min 4 chars)."
                return false
            }

            val session = loginUseCase(email, password)

            // persist session
            store.setAuthToken(session.token)
            store.setLoggedIn(true)
            return true

        } catch (e: ClientRequestException) {
            // 4xx
            error = "Invalid credentials."
            return false
        } catch (e: ServerResponseException) {
            // 5xx
            error = "Server error. Try again."
            return false
        } catch (e: Exception) {
            error = e.message ?: "Login failed"
            return false
        } finally {
            loading = false
        }
    }

    fun logout() {
        store.setLoggedIn(false)
        store.setAuthToken(null)
        password = ""
    }
}
