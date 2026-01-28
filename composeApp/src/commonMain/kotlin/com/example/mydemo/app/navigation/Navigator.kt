package com.example.mydemo.app.navigation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class Navigator(start: Screen) {
    var current by mutableStateOf(start)
        private set

    fun navigate(to: Screen) {
        current = to
    }

    fun replace(to: Screen) {
        current = to
    }
}
