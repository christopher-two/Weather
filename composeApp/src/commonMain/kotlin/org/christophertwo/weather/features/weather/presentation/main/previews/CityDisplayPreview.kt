package org.christophertwo.weather.features.weather.presentation.main.previews

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import org.christophertwo.weather.features.weather.presentation.main.components.CityDisplay
import org.christophertwo.weather.features.weather.presentation.main.state.CityState
import org.christophertwo.weather.presentation.theme.WeatherTheme

@Preview
@Composable
fun CityDisplayPreview() {
    WeatherTheme {
        Column {
            CityDisplay(cityState = CityState(text = "Los\nAngeles"), onClick = {})
            CityDisplay(cityState = CityState(isLoading = true), onClick = {}, isLoading = true)
            CityDisplay(cityState = CityState(isEmpty = true), onClick = {}, isLoading = false)
            CityDisplay(cityState = CityState(), onClick = {}, error = "Error cargando ciudad")
        }
    }
}
