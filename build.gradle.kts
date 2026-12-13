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

    compilerOptions {
        freeCompilerArgs.add("-Xcontext-parameters")
    }
}

application {
    mainClass.set("MainKt") // or `mainClass = "MainKt"`
}