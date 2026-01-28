package com.example.mydemo.app.domain.usecase

import com.example.mydemo.app.domain.model.UserSession
import com.example.mydemo.app.domain.repository.AuthRepository

class LoginUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke(email: String, password: String): UserSession =
        repo.login(email.trim(), password)
}
