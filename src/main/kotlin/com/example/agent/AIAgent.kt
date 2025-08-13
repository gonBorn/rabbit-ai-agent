package com.example.agent

import com.aallam.openai.api.chat.ChatCompletionRequest
import com.aallam.openai.api.chat.ChatMessage
import com.aallam.openai.api.chat.ChatRole
import com.aallam.openai.api.model.ModelId
import io.github.cdimascio.dotenv.dotenv
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

class AIAgent {

    private val dotenv = dotenv()
    private val apiKey: String = dotenv["API_KEY"]
    private val baseUrl: String = dotenv["OPENAI_BASE_URL"]
    private val httpClient: HttpClient

    init {
        httpClient = HttpClient(CIO) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                })
            }
            defaultRequest {
                url(baseUrl)
                header(HttpHeaders.Authorization, "Bearer $apiKey")
                contentType(ContentType.Application.Json)
            }
        }
    }

    suspend fun generateCommand(prompt: String): String {
        val chatCompletionRequest = ChatCompletionRequest(
            model = ModelId("claude-sonnet-4-20250514"),
            messages = listOf(
                ChatMessage(
                    role = ChatRole.System,
                    content = "You are an AI assistant that can interact with a file system. The user will provide a prompt, and you will generate a command to be executed. The available commands are: read <filename>, write <filename> <content>. For example, to read a file named 'test.txt', you should output: 'read test.txt'. To write 'Hello World' to a file named 'test.txt', you should output: 'write test.txt Hello World'."
                ),
                ChatMessage(
                    role = ChatRole.User,
                    content = prompt
                )
            )
        )

        val response: JsonObject = httpClient.post("v1/chat/completions") {
            setBody(chatCompletionRequest)
        }.body()

        return response["choices"]!!.jsonArray[0].jsonObject["message"]!!.jsonObject["content"]!!.jsonPrimitive.content
    }
}