package com.example.agent

import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.Serializable

@Serializable
data class ChatRequest(
  val prompt: String,
)

@Serializable
data class ChatResponse(
  val output: String,
)

fun startWebServer(
  aiAgent: AIAgent,
  fileAgent: FileAgent,
) {
  embeddedServer(Netty, port = 8080) {
    install(ContentNegotiation) {
      json()
    }
    routing {
      post("/chat") {
        val request = call.receive<ChatRequest>()
        val output = aiAgent.run(request.prompt, fileAgent)
        call.respond(ChatResponse(output))
      }
    }
  }.start(wait = true)
}
