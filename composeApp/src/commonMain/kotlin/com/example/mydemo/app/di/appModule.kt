package com.example.mydemo.app.di

import com.example.mydemo.app.auth.AuthViewModel
import com.example.mydemo.app.data.remote.AuthApi
import com.example.mydemo.app.data.remote.KtorAuthApi
import com.example.mydemo.app.data.repository.AuthRepositoryImpl
import com.example.mydemo.app.domain.repository.AuthRepository
import com.example.mydemo.app.domain.usecase.LoginUseCase
import com.example.mydemo.network.HttpClientFactory
import io.ktor.client.HttpClient
import org.koin.dsl.module

val appModule = module {

    single { HttpClientFactory() }
    single<HttpClient> { get<HttpClientFactory>().create("https://httpbin.org/") }


    // Data
    single<AuthApi> { KtorAuthApi(get()) }
    single<AuthRepository> { AuthRepositoryImpl(get()) }

    // Domain
    single { LoginUseCase(get()) }

    // Presentation
    single { AuthViewModel(store = get(), loginUseCase = get()) }
}
