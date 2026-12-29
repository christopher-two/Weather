package org.christophertwo.weather.features.weather.presentation.main.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import org.christophertwo.weather.features.weather.presentation.main.layouts.MainWideLayout
import org.christophertwo.weather.features.weather.presentation.main.state.MainState
import org.christophertwo.weather.presentation.theme.WeatherTheme

@Preview(showBackground = true, widthDp = 1280, heightDp = 720)
@Composable
fun MainWideLayoutPreview() {
    WeatherTheme {
        MainWideLayout(
            state = MainState(),
            onIntent = {}
        )
    }
}
