package com.example.mydemo.app.data.remote

import com.example.mydemo.app.data.remote.dto.LoginRequest
import com.example.mydemo.app.data.remote.dto.LoginResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.url
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.client.statement.request
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.isSuccess

class KtorAuthApi(
    private val client: HttpClient
) : AuthApi {

    override suspend fun login(body: LoginRequest): LoginResponse {
        val path = "get"

        // ✅ this prints the final URL that will be used (baseUrl + path)
        // (Assuming you set baseUrl in DefaultRequest in HttpClientFactory)
        println("LOGIN REQUEST -> $path")

        val response = client.get("get") {  // ✅ NOT "auth/login" for httpbin
            contentType(ContentType.Application.Json)
        }
        println("FULL URL = ${response.request.url}")
        println("STATUS = ${response.status}")
        println("RAW = ${response.bodyAsText()}")

        val fullUrl = response.request.url.toString()
        val status = response.status

        println("LOGIN RESPONSE url=$fullUrl status=$status")

        if (!status.isSuccess()) {
            val raw = response.bodyAsText()
            println("LOGIN ERROR BODY: $raw")
            throw RuntimeException("Login failed: HTTP $status")
        }

        return try {
            val parsed: LoginResponse = response.body()
            println("LOGIN SUCCESS PARSED: $parsed")
            parsed
        } catch (e: Exception) {
            val raw = response.bodyAsText()
            println("LOGIN PARSE ERROR url=$fullUrl status=$status raw=$raw error=${e.message}")
            throw e
        }
    }
}
