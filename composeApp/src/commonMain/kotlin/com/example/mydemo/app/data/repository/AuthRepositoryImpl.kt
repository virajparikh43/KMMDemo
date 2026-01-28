package com.example.mydemo.app.data.repository

import com.example.mydemo.app.data.remote.AuthApi
import com.example.mydemo.app.data.remote.dto.LoginRequest
import com.example.mydemo.app.domain.model.UserSession
import com.example.mydemo.app.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val api: AuthApi
) : AuthRepository {

    override suspend fun login(email: String, password: String): UserSession {
        val res = api.login(LoginRequest(email, password))
        return UserSession(token = res.token, userId = res.userId)
    }
}
