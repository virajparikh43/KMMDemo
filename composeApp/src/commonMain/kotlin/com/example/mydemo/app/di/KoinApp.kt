package com.example.mydemo.app.di

import androidx.compose.runtime.Composable
import org.koin.compose.KoinApplication

@Composable
fun KoinApp(content: @Composable () -> Unit) {
    KoinApplication(application = {
        modules(commonModule, appModule, platformModule())
    }) {
        content()
    }
}
