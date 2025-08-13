import com.example.agent.AIAgent
import com.example.agent.FileAgent
import com.example.agent.startWebServer

fun main() {
  val aiAgent = AIAgent()
  val fileAgent = FileAgent()
  startWebServer(aiAgent, fileAgent)
}
