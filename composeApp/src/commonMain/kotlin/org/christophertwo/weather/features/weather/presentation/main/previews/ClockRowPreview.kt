package org.christophertwo.weather.features.weather.presentation.main.previews

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import org.christophertwo.weather.features.weather.presentation.main.components.ClockRow
import org.christophertwo.weather.features.weather.presentation.main.state.DateState
import org.christophertwo.weather.features.weather.presentation.main.state.SecondsState
import org.christophertwo.weather.features.weather.presentation.main.state.TimeState
import org.christophertwo.weather.presentation.theme.WeatherTheme

@Preview
@Composable
fun ClockRowPreview() {
    WeatherTheme {
        Column {
            ClockRow(
                timeState = TimeState(hours = "08", minutes = "40"),
                dateState = DateState(day = "Thu,", date = "20 Mar"),
                secondsState = SecondsState(prev = "14", current = "15", next = "16")
            )

            ClockRow(
                timeState = TimeState(isLoading = true),
                dateState = DateState(isLoading = true),
                secondsState = SecondsState(isLoading = true),
                isLoading = true
            )

            ClockRow(
                timeState = TimeState(isEmpty = true),
                dateState = DateState(isEmpty = true),
                secondsState = SecondsState(isEmpty = true)
            )

            ClockRow(
                timeState = TimeState(),
                dateState = DateState(),
                secondsState = SecondsState(),
                error = "Error cargando hora"
            )
        }
    }
}
