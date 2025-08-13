import com.example.agent.AIAgent
import com.example.agent.FileAgent
import kotlinx.coroutines.runBlocking

fun main(args: Array<String>) = runBlocking {
    if (args.isEmpty()) {
        println("Usage: <prompt>")
        return@runBlocking
    }

    val prompt = args.joinToString(" ")
    val aiAgent = AIAgent()
    val fileAgent = FileAgent()

    val command = aiAgent.generateCommand(prompt)
    println("Generated command: $command")

    val commandParts = command.split(" ")
    when (commandParts[0]) {
        "read" -> {
            if (commandParts.size < 2) {
                println("Usage: read <filename>")
                return@runBlocking
            }
            val fileName = commandParts[1]
            val content = fileAgent.readFile(fileName)
            println(content)
        }
        "write" -> {
            if (commandParts.size < 3) {
                println("Usage: write <filename> <content>")
                return@runBlocking
            }
            val fileName = commandParts[1]
            val content = commandParts.slice(2..commandParts.lastIndex).joinToString(" ")
            fileAgent.writeFile(fileName, content)
            println("File '$fileName' written successfully.")
        }
        else -> {
            println("Unknown command: ${commandParts[0]}")
        }
    }
}