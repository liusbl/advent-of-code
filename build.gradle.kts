plugins {
    kotlin("jvm") version "2.3.0"
    kotlin("plugin.compose") version "2.3.0"      // Compose compiler plugin, must match your Kotlin version
    id("org.jetbrains.compose") version "1.10.0"  // Compose Multiplatform plugin, see note below
    application
}

group = "com.liusbl"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    google()
}

dependencies {
    implementation(compose.desktop.currentOs)
    implementation(compose.material3)  // optional: Material 3 components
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
    mainClass.set("MainKt")
}