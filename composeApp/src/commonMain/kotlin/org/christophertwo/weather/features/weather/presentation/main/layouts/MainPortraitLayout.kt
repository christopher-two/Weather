package org.christophertwo.weather.features.weather.presentation.main.layouts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import network.chaintech.sdpcomposemultiplatform.sdp
import org.christophertwo.weather.features.weather.presentation.main.components.CityDisplay
import org.christophertwo.weather.features.weather.presentation.main.components.ClockRow
import org.christophertwo.weather.features.weather.presentation.main.components.WeatherInfo
import org.christophertwo.weather.features.weather.presentation.main.intent.MainIntent
import org.christophertwo.weather.features.weather.presentation.main.intent.OpenCitySearchIntent
import org.christophertwo.weather.features.weather.presentation.main.state.MainState
import org.christophertwo.weather.features.weather.presentation.main.style.WeatherBackgroundColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainPortraitLayout(
    state: MainState,
    onIntent: (MainIntent) -> Unit
) {
    val backgroundColor = WeatherBackgroundColor.resolve(state.backgroundColor)

    Scaffold(
        containerColor = backgroundColor,
        content = { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(backgroundColor)
                    .padding(padding)
                    .padding(horizontal = 24.sdp, vertical = 32.sdp)
            ) {
                item {
                    ClockRow(
                        timeState = state.time,
                        dateState = state.date,
                        secondsState = state.seconds,
                        isLoading = state.time.isLoading || state.date.isLoading || state.seconds.isLoading,
                        error = state.time.error ?: state.date.error ?: state.seconds.error
                    )
                }

                item { Spacer(modifier = Modifier.height(32.sdp)) }

                item {
                    CityDisplay(
                        cityState = state.city,
                        onClick = { onIntent(OpenCitySearchIntent) },
                        isLoading = state.city.isLoading,
                        error = state.city.error
                    )
                }

                item { Spacer(modifier = Modifier.height(24.sdp)) }

                item {
                    WeatherInfo(
                        weatherState = state.weather,
                        isLoading = state.weather.isLoading,
                        error = state.weather.error
                    )
                }
            }
        }
    )
}
