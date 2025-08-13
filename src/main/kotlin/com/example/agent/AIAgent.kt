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
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

@Serializable
data class ToolCall(
  val tool: String,
  val arguments: Arguments,
)

@Serializable
data class Arguments(
  val fileName: String,
  val content: String? = null,
)

class AIAgent {
  private val dotenv = dotenv()
  private val apiKey: String = dotenv["API_KEY"]
  private val baseUrl: String = dotenv["OPENAI_BASE_URL"]
  private val httpClient: HttpClient
  private val json = Json { ignoreUnknownKeys = true }

  init {
    httpClient =
      HttpClient(CIO) {
        install(ContentNegotiation) {
          json(json)
        }
        defaultRequest {
          url(baseUrl)
          header(HttpHeaders.Authorization, "Bearer $apiKey")
          contentType(ContentType.Application.Json)
        }
      }
  }

  suspend fun run(
    prompt: String,
    fileAgent: FileAgent,
  ): String {
    val systemPrompt =
      """
      You are an AI assistant that can interact with a file system by calling tools.
      The user will provide a prompt, and you will decide which tool to call.
      You must respond with a single JSON object that specifies the tool to call and its arguments.

      The available tools are:
      1. `readFile`
         - Description: Reads the content of a specified file.
         - Arguments:
           - `fileName`: string (The name of the file to read.)

      2. `writeFile`
         - Description: Writes content to a specified file.
         - Arguments:
           - `fileName`: string (The name of the file to write to.)
           - `content`: string (The content to write into the file.)

      Example 1:
      User prompt: "read the file named 'test.txt'"
      Your response:
      {
        "tool": "readFile",
        "arguments": {
          "fileName": "test.txt"
        }
      }

      Example 2:
      User prompt: "write 'Hello World' to a file named 'test.txt'"
      Your response:
      {
        "tool": "writeFile",
        "arguments": {
          "fileName": "test.txt",
          "content": "Hello World"
        }
      }

      Now, generate the JSON for the following user prompt.
      """.trimIndent()

    val chatCompletionRequest =
      ChatCompletionRequest(
        model = ModelId("claude-sonnet-4-20250514"),
        messages =
          listOf(
            ChatMessage(
              role = ChatRole.System,
              content = systemPrompt,
            ),
            ChatMessage(
              role = ChatRole.User,
              content = prompt,
            ),
          ),
      )

    val response: JsonObject =
      httpClient
        .post("v1/chat/completions") {
          setBody(chatCompletionRequest)
        }.body()

    val responseContent =
      response["choices"]!!
        .jsonArray[0]
        .jsonObject["message"]!!
        .jsonObject["content"]!!
        .jsonPrimitive
        .content

    return try {
      val toolCall = json.decodeFromString<ToolCall>(responseContent)
      when (toolCall.tool) {
        "readFile" -> fileAgent.readFile(toolCall.arguments.fileName)
        "writeFile" -> {
          val content = toolCall.arguments.content ?: ""
          fileAgent.writeFile(toolCall.arguments.fileName, content)
        }
        else -> "Unknown tool: ${toolCall.tool}"
      }
    } catch (e: Exception) {
      "Error parsing tool call: ${e.message}"
    }
  }
}
