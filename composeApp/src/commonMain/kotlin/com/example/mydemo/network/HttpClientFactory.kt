package com.example.mydemo.network

import io.ktor.client.*

expect class HttpClientFactory() {
    fun create(baseUrl: String): HttpClient
}
