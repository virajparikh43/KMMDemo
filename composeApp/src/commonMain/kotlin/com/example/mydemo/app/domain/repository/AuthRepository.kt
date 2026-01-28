package com.example.mydemo.app.domain.repository

import com.example.mydemo.app.domain.model.UserSession


interface AuthRepository {
    suspend fun login(email: String, password: String): UserSession
}
