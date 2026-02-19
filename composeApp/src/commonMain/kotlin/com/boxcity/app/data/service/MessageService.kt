package com.boxcity.app.data.service

import com.boxcity.app.data.model.MessagePayload
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object MessageService {

    const val BASE_URL = "http://fila.redecity.com.br/publish" // Adjust the endpoint as needed

    @PublishedApi
    internal val client = HttpClient {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                prettyPrint = true
                isLenient = true
            })
        }
    }

    suspend inline fun <reified T> publish(payload: MessagePayload<T>): Result<HttpResponse> {
        return try {
            val response = client.post(BASE_URL) {
                contentType(ContentType.Application.Json)
                setBody(payload)
            }
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
