package com.example.agent

import io.github.cdimascio.dotenv.dotenv
import java.io.File

class FileAgent {
    private val dotenv = dotenv()
    private val filePath: String = dotenv["FILE_PATH"] ?: throw IllegalArgumentException("FILE_PATH not set in .env file")
    private val apiKey: String = dotenv["API_KEY"] ?: throw IllegalArgumentException("API_KEY not set in .env file")

    init {
        val file = File(filePath)
        if (!file.exists()) {
            file.mkdirs()
        }
    }

    fun readFile(fileName: String): String {
        val file = File(filePath, fileName)
        if (!file.exists()) {
            return "File not found: $fileName"
        }
        return file.readText()
    }

    fun writeFile(fileName: String, content: String) {
        val file = File(filePath, fileName)
        file.writeText(content)
    }
}
