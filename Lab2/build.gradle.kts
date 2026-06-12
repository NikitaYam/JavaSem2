import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

plugins {
    id("java")
    application
    id("com.gradleup.shadow") version "8.3.10"
}

group = "org.example"
version = "1.0-SNAPSHOT"

application {
    mainClass = "org.example.Main"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":string-utils"))

    implementation("org.apache.commons:commons-lang3:3.14.0")
    implementation("org.slf4j:slf4j-api:2.0.9")
    implementation("ch.qos.logback:logback-classic:1.4.11")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

//tasks.test {
//    useJUnitPlatform()
//}

tasks.named<JavaExec>("run") {
    standardInput = System.`in`
}

tasks.shadowJar {
    manifest {
        attributes(Pair("Main-Class", "org.example.Main"))
    }
}

abstract class PrintInfoTask : DefaultTask() {

    @TaskAction
    fun print() {
        println("======================================")
        println("My first project")
        println("Project: ${project.name}")
        println("Gradle Version: ${project.gradle.gradleVersion}")
        println("======================================")
    }
}

tasks.register<PrintInfoTask>("printInfo") {
    group = "Custom"
    description = "Print info about project"
}

abstract class GenerateTask : DefaultTask() {

    @TaskAction
    fun generate() {
        val resourcesDir = project.file("src/main/resources")
        resourcesDir.mkdirs()
        val outputFile = File(resourcesDir, "build-passport.properties")
        val formatter = DateTimeFormatter.ofPattern("HH.mm.ss dd-MM-yyyy")
        outputFile.writeText(
            """
            username=${System.getenv("USERNAME") ?: System.getenv("USER") ?: "unknown"}
            os.name=${System.getProperty("os.name")}
            java.version=${System.getProperty("java.version")}
            build.date=${LocalDateTime.now().format(formatter)}
            greeting=Сборка проекта ${project.name} успешно выполнена!
            """.trimIndent()
        )
        println("Build passport written in ${outputFile.absolutePath}")
    }
}

tasks.register<GenerateTask>("generateBuildInfo") {
    group = "Custom"
    description = "Generates build-passport.properties with system info"
}

tasks.named("processResources") {
    dependsOn(tasks.named("generateBuildInfo"))
}
