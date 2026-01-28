package com.example.mydemo.app.di

import com.example.mydemo.app.data.SessionStore
import org.koin.dsl.module

val commonModule = module {
    single { SessionStore(get()) }
}
