package com.example.mydemo.app.data.remote

import com.example.mydemo.app.data.remote.dto.LoginRequest
import com.example.mydemo.app.data.remote.dto.LoginResponse

interface AuthApi {
    suspend fun login(body: LoginRequest): LoginResponse
}
