package org.christophertwo.weather.features.weather.presentation.main.previews

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import org.christophertwo.weather.features.weather.presentation.main.components.SunInfo
import org.christophertwo.weather.features.weather.presentation.main.state.SunState
import org.christophertwo.weather.presentation.theme.WeatherTheme

@Preview
@Composable
fun SunInfoPreview() {
    WeatherTheme {
        Column {
            SunInfo(sunState = SunState(info = "Sun \uD83C\uDF1E · 10h 06m", range = "07:12 - 17:17"))
            SunInfo(sunState = SunState(isLoading = true), isLoading = true)
            SunInfo(sunState = SunState(isEmpty = true))
            SunInfo(sunState = SunState(), error = "Error cargando info solar")
        }
    }
}
