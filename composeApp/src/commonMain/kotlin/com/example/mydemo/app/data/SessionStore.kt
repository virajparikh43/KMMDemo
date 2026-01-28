package com.example.mydemo.app.data

import com.russhwolf.settings.Settings

class SessionStore(private val settings: Settings) {

    fun isLoggedIn(): Boolean = settings.getBoolean(KEY_IS_LOGGED_IN, false)
    fun setLoggedIn(value: Boolean) = settings.putBoolean(KEY_IS_LOGGED_IN, value)

    fun getSavedEmail(): String = settings.getString(KEY_SAVED_EMAIL, "")
    fun setSavedEmail(value: String) = settings.putString(KEY_SAVED_EMAIL, value)

    fun getAuthToken(): String? {
        val t = settings.getString(KEY_AUTH_TOKEN, "")
        return t.ifBlank { null }
    }

    fun setAuthToken(token: String?) {
        settings.putString(KEY_AUTH_TOKEN, token ?: "")
    }

    private companion object {
        const val KEY_IS_LOGGED_IN = "is_logged_in"
        const val KEY_SAVED_EMAIL = "saved_email"
        const val KEY_AUTH_TOKEN = "auth_token"
    }
}
