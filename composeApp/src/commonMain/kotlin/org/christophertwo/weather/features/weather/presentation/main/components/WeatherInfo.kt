package org.christophertwo.weather.features.weather.presentation.main.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import org.christophertwo.weather.features.weather.presentation.main.state.WeatherState
import org.christophertwo.weather.features.weather.presentation.main.style.SizeTokensProvider

@Composable
fun WeatherInfo(
    weatherState: WeatherState,
    isLoading: Boolean = false,
    error: String? = null,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    if (error != null) {
        Text(text = error, color = colorScheme.error, modifier = modifier)
        return
    }

    val loading = isLoading || weatherState.isLoading
    val currentError = error ?: weatherState.error
    val tokens = SizeTokensProvider.of(compact)

    if (currentError != null) {
        Text(text = currentError, color = colorScheme.error, modifier = modifier)
        return
    }

    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        if (loading) {
            Box(
                modifier = Modifier
                    .height(if (compact) tokens.smallH else tokens.bigBoxH)
                    .fillMaxWidth(0.6f)
                    .background(colorScheme.onBackground.copy(alpha = 0.12f))
            )
            Spacer(modifier = Modifier.height(tokens.spacerSmall))
            Box(
                modifier = Modifier
                    .height(if (compact) tokens.smallH else tokens.smallH)
                    .fillMaxWidth(0.4f)
                    .background(colorScheme.onBackground.copy(alpha = 0.12f))
            )
            return
        }

        if (weatherState.isEmpty) {
            Text(
                text = "No hay datos del clima disponibles",
                color = colorScheme.onBackground.copy(alpha = 0.6f)
            )
            return
        }

        weatherState.description?.let {
            Text(
                text = it,
                fontSize = tokens.dateFont,
                fontWeight = FontWeight.Medium,
                color = colorScheme.onBackground.copy(alpha = 0.8f)
            )
            Spacer(modifier = Modifier.height(tokens.spacerSmall))
        }

        Text(
            text = weatherState.temperature,
            fontSize = tokens.timeFont,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(tokens.spacerSmall))

        Column {
            weatherState.humidity?.let {
                Text(
                    text = "Humedad: $it",
                    fontSize = tokens.dateFont,
                    color = colorScheme.onBackground.copy(alpha = 0.85f)
                )
            }
            weatherState.pressure?.let {
                Text(
                    text = "Presión: $it",
                    fontSize = tokens.dateFont,
                    color = colorScheme.onBackground.copy(alpha = 0.85f)
                )
            }
            weatherState.windSpeed?.let {
                Text(
                    text = "Viento: $it",
                    fontSize = tokens.dateFont,
                    color = colorScheme.onBackground.copy(alpha = 0.85f)
                )
            }
        }
    }
}
