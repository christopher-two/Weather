package org.christophertwo.weather

import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Weather",
    ) {
        val windowSize = LocalWindowInfo.current.containerSize
        if (windowSize.width > 0 && windowSize.height > 0) {
            App()
        }
    }
}
