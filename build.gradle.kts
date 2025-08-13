plugins {
  kotlin("jvm") version "2.1.20"
  kotlin("plugin.serialization") version "2.1.20"
  id("org.jlleitschuh.gradle.ktlint") version "12.3.0"
  application
}

group = "io.github.gonborn"
version = "1.0-SNAPSHOT"

repositories {
  mavenCentral()
}

dependencies {
  implementation("io.ktor:ktor-client-content-negotiation:2.3.12")
  implementation("io.ktor:ktor-serialization-kotlinx-json:2.3.12")
  implementation("io.ktor:ktor-client-cio:2.3.12")
  implementation("com.aallam.openai:openai-client:3.8.0")
  implementation("io.github.cdimascio:dotenv-kotlin:6.4.1")
  implementation("org.slf4j:slf4j-simple:2.0.13")
  implementation("io.ktor:ktor-server-core:2.3.12")
  implementation("io.ktor:ktor-server-netty:2.3.12")
  implementation("io.ktor:ktor-server-content-negotiation:2.3.12")
  testImplementation(kotlin("test"))
}

tasks.test {
  useJUnitPlatform()
}
kotlin {
  jvmToolchain(21)
}
application {
  mainClass.set("MainKt")
}

tasks.withType<JavaExec> {
  standardInput = System.`in`
}
