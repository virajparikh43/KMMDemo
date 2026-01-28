package com.example.mydemo.network

import io.ktor.client.*
import io.ktor.client.engine.okhttp.*
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.client.request.header
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

actual class HttpClientFactory {
    actual fun create(baseUrl: String): HttpClient {
        return HttpClient(OkHttp) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    explicitNulls = false
                })
            }
            install(Logging) {
                logger = Logger.DEFAULT // prints to Logcat on Android
                level = LogLevel.ALL    // HEADERS + BODY
            }
            install(DefaultRequest) {
                url(baseUrl)
                header(HttpHeaders.Accept, ContentType.Application.Json)
            }
        }
    }
}