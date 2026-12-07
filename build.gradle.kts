plugins {
    kotlin("jvm") version "2.4.10"

    // Plugin for Dokka - KDoc generating tool
    id("org.jetbrains.dokka") version "2.2.0"

    // Plugin for code coverage
    jacoco

    // Plugin for Ktlint
    id("org.jlleitschuh.gradle.ktlint") version "14.0.1"

    application
}

group = "ie.setu"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // JUnit testing
    testImplementation(kotlin("test-junit5"))
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // XML persistence
    implementation("tools.jackson.core:jackson-databind:3.1.4")
    implementation("tools.jackson.module:jackson-module-kotlin:3.1.4")
    implementation("tools.jackson.dataformat:jackson-dataformat-xml:3.1.4")
}

kotlin {
    jvmToolchain(25)
}

application {
    mainClass.set("MainKt")
}

tasks.test {
    useJUnitPlatform()
    finalizedBy(tasks.jacocoTestReport)
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)

    reports {
        html.required.set(true)
        xml.required.set(true)
    }
}

tasks.register("generateProjectReports") {
    group = "verification"
    description = "Generates test, coverage, code quality and documentation reports"

    dependsOn(
        "test",
        "jacocoTestReport",
        "ktlintCheck",
        "dokkaGenerate",
    )
}
