plugins {
    kotlin("jvm") version "2.3.0"
    application
}

group = "com.liusbl"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(24)

    sourceSets {
        main {
            kotlin.srcDir("src/jvmMain/kotlin")
        }
    }
}

application {
    mainClass.set("MainKt") // or `mainClass = "MainKt"`
}