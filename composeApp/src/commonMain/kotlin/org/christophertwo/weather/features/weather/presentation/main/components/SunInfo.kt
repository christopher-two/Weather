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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import network.chaintech.sdpcomposemultiplatform.sdp
import network.chaintech.sdpcomposemultiplatform.ssp
import org.christophertwo.weather.features.weather.presentation.main.state.SunState

@Composable
fun SunInfo(
    sunState: SunState,
    isLoading: Boolean = false,
    error: String? = null,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    if (error != null) {
        Text(text = error, color = colorScheme.error, modifier = modifier)
        return
    }

    if (isLoading) {
        val placeholderHeight = if (compact) 14.sdp else 18.sdp
        val placeholderGap = if (compact) 4.sdp else 6.sdp
        Column(modifier = modifier) {
            Box(
                modifier = Modifier
                    .height(placeholderHeight)
                    .fillMaxWidth(0.4f)
                    .background(colorScheme.onBackground.copy(alpha = 0.12f))
            )
            Spacer(modifier = Modifier.height(placeholderGap))
            Box(
                modifier = Modifier
                    .height(placeholderHeight)
                    .fillMaxWidth(0.3f)
                    .background(colorScheme.onBackground.copy(alpha = 0.12f))
            )
        }
        return
    }

    if (sunState.isEmpty) {
        Text(
            text = "Información solar no disponible",
            color = colorScheme.onBackground.copy(alpha = 0.6f),
            modifier = modifier
        )
        return
    }

    val sunFont = if (compact) 16.ssp else 18.ssp
    Column(modifier = modifier) {
        Text(
            text = sunState.info,
            fontSize = sunFont,
            fontWeight = FontWeight.Medium,
            color = colorScheme.onBackground
        )
        Text(
            text = sunState.range,
            fontSize = sunFont,
            fontWeight = FontWeight.Medium,
            color = colorScheme.onBackground
        )
    }
}
