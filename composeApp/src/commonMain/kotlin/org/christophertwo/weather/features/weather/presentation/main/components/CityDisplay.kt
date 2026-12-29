package org.christophertwo.weather.features.weather.presentation.main.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import network.chaintech.sdpcomposemultiplatform.sdp
import network.chaintech.sdpcomposemultiplatform.ssp
import org.christophertwo.weather.features.weather.presentation.main.state.CityState

@Composable
fun CityDisplay(
    cityState: CityState,
    onClick: () -> Unit,
    isLoading: Boolean = false,
    error: String? = null,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    if (error != null) {
        Text(
            text = error,
            color = colorScheme.error,
            modifier = modifier.clickable(onClick = onClick)
        )
        return
    }

    if (isLoading) {
        Box(modifier = modifier.clickable(onClick = onClick)) {
            Column {
                val placeholderHeight = if (compact) 40.sdp else 48.sdp
                val placeholderGap = if (compact) 6.sdp else 8.sdp
                Box(
                    modifier = Modifier
                        .height(placeholderHeight)
                        .fillMaxWidth(0.6f)
                        .background(colorScheme.onBackground.copy(alpha = 0.12f))
                )
                Spacer(modifier = Modifier.height(placeholderGap))
                Box(
                    modifier = Modifier
                        .height(placeholderHeight)
                        .fillMaxWidth(0.5f)
                        .background(colorScheme.onBackground.copy(alpha = 0.12f))
                )
            }
        }
        return
    }

    if (cityState.isEmpty) {
        Text(
            text = "Ciudad no disponible",
            color = colorScheme.onBackground.copy(alpha = 0.6f),
            modifier = modifier.clickable(onClick = onClick)
        )
        return
    }

    val cityFont = if (compact) 32.ssp else 40.ssp
    val cityLine = if (compact) 36.ssp else 44.ssp
    Text(
        modifier = modifier.clickable(onClick = onClick),
        text = cityState.text,
        fontSize = cityFont,
        fontWeight = FontWeight.Bold,
        color = colorScheme.onBackground,
        lineHeight = cityLine
    )
}
