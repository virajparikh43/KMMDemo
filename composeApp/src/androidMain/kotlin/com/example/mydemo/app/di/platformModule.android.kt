package com.example.mydemo.app.di

import android.content.Context
import com.russhwolf.settings.Settings
import com.russhwolf.settings.SharedPreferencesSettings
import org.koin.dsl.module

actual fun platformModule() = module {
    single<Settings> {
        val ctx = AppContextHolder.appContext
        val prefs = ctx.getSharedPreferences("app_settings", Context.MODE_PRIVATE)
        SharedPreferencesSettings(prefs)
    }
}