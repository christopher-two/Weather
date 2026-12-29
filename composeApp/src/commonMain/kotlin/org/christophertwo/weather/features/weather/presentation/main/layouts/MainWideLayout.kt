package org.christophertwo.weather.features.weather.presentation.main.layouts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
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
fun MainWideLayout(
    state: MainState,
    onIntent: (MainIntent) -> Unit
) {
    val backgroundColor = WeatherBackgroundColor.resolve(state.backgroundColor)

    Scaffold(containerColor = backgroundColor) { padding ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundColor)
                .padding(padding)
                .padding(horizontal = 24.sdp, vertical = 40.sdp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(
                modifier = Modifier
                    .weight(0.55f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.Start
            ) {
                Box(
                    modifier = Modifier
                        .weight(0.6f)
                        .fillMaxWidth()
                ) {
                    ClockRow(
                        timeState = state.time,
                        dateState = state.date,
                        secondsState = state.seconds,
                        isLoading = state.time.isLoading || state.date.isLoading || state.seconds.isLoading,
                        error = state.time.error ?: state.date.error ?: state.seconds.error,
                        compact = true
                    )
                }

                Box(
                    modifier = Modifier
                        .weight(0.3f)
                        .fillMaxWidth()
                ) {
                    CityDisplay(
                        cityState = state.city,
                        onClick = { onIntent(OpenCitySearchIntent) },
                        isLoading = state.city.isLoading,
                        error = state.city.error,
                        modifier = Modifier,
                        compact = true
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(0.45f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.End
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight(),
                    contentAlignment = Alignment.TopEnd
                ) {
                    WeatherInfo(
                        weatherState = state.weather,
                        isLoading = state.weather.isLoading,
                        error = state.weather.error,
                        modifier = Modifier,
                        compact = true
                    )
                }
            }
        }
    }
}
