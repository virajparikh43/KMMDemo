package com.example.mydemo

import androidx.compose.runtime.Composable
import com.example.app.App
import com.example.mydemo.app.di.appModule
import com.example.mydemo.app.di.commonModule
import com.example.mydemo.app.di.platformModule
import org.koin.compose.KoinApplication

@Composable
fun AppRoot() {
    KoinApplication(application = {
        modules(commonModule, appModule, platformModule())
    }) {
        App()
    }
}
