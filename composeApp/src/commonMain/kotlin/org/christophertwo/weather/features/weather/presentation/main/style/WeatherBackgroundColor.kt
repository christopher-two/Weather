package org.christophertwo.weather.features.weather.presentation.main.style

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object WeatherBackgroundColor {
    @Composable
    fun resolve(backgroundColor: Long?): Color {
        return backgroundColor?.let { Color(it.toULong()) }
            ?: if (isSystemInDarkTheme()) Color(0xFF121212) else Color(0xFFFFFFFF)
    }
}
