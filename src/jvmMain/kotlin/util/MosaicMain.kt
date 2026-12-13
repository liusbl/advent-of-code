package util

import androidx.compose.runtime.*
import com.jakewharton.mosaic.runMosaic
import com.jakewharton.mosaic.ui.Text
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

/**
 * Instructions:
 * - Run ./gradlew installDist
 * - Launch Ghostty or Powershell in build\install\advent-of-code\bin
 * - Call $env:JAVA_HOME = "C:\Users\liudv\.jdks\openjdk-24.0.2"
 * - Call .\advent-of-code.bat
 * - To rerun, call ./gradlew installDist from the IDE and .\advent-of-code.bat from the terminal, again.
 */
suspend fun main() {
    runMosaic {
        var count by remember { mutableIntStateOf(0) }

        Text("The count is: $count")

        LaunchedEffect(Unit) {
            for (i in 1..20) {
                delay(250.milliseconds)
                count = i
            }
        }
    }
}