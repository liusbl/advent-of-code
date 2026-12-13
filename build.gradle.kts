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
    implementation("com.jakewharton.mosaic:mosaic-runtime:0.18.0")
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
    mainClass.set("util.MosaicMainKt")
    applicationDefaultJvmArgs = listOf("--enable-native-access=ALL-UNNAMED") // Prevents a random mosaic warning
}

tasks.named<Sync>("installDist") {
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    exclude { it.name.endsWith(".jar") && it.file.length() < 1024 }
}