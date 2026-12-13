package util

import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() {
    application {
        Window(onCloseRequest = ::exitApplication, title = "My App") {
            var count by remember { mutableStateOf(0) }
            Button(onClick = { count++ }) {
                Text("Clicked $count times")
            }
        }
    }
}