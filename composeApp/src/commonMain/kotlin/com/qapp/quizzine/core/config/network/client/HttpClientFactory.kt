package com.qapp.quizzine.core.config.network.client

import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object HttpClientFactory {

    fun create(engine: HttpClientEngine): HttpClient {
        return HttpClient(engine) {
            install(ContentNegotiation) {
                json(
                    json = Json {
                        ignoreUnknownKeys = true
                        coerceInputValues = true
                        isLenient = true
                        encodeDefaults = true
                    }
                )
            }
            install(HttpTimeout) {
                socketTimeoutMillis = 60_000L
                requestTimeoutMillis = 60_000L
                connectTimeoutMillis = 60_000L
            }
            install(Logging) {
                logger = object : Logger {
                    override fun log(message: String) {
                        println("KTOR_LOG: $message")
                    }
                }
                level = LogLevel.ALL
            }
            defaultRequest {
                contentType(ContentType.Application.Json)
                
                // 1. Mandatory for Ngrok free tier to skip the warning page
                header("ngrok-skip-browser-warning", "true")
                
                // 2. Mimic a real browser User-Agent to bypass Ngrok/Server bot detection
                // This is the "Deep Fix" for the hang after BODY END. 
                // Postman/Browser work because they provide their own allowed User-Agent.
                header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36")
                
                // 3. Force connection close to prevent Ngrok tunnel keep-alive hangs
                header("Connection", "close")
                
                // 4. Ensure we explicitly accept JSON
                header("Accept", "application/json")
            }
        }
    }
}
