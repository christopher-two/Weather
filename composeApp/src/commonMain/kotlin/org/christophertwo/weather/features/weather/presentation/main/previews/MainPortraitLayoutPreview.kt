package org.christophertwo.weather.features.weather.presentation.main.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import org.christophertwo.weather.features.weather.presentation.main.layouts.MainPortraitLayout
import org.christophertwo.weather.features.weather.presentation.main.state.MainState
import org.christophertwo.weather.presentation.theme.WeatherTheme

@Preview
@Composable
fun MainPortraitLayoutPreview() {
    WeatherTheme {
        MainPortraitLayout(
            state = MainState(),
            onIntent = {}
        )
    }
}
