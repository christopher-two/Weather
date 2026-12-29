package org.christophertwo.weather.features.weather.presentation.main.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import network.chaintech.sdpcomposemultiplatform.sdp
import org.christophertwo.weather.features.weather.presentation.main.style.SizeTokensProvider

@Composable
fun SecondsStack(
    prev: String,
    current: String,
    next: String,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    val tokens = SizeTokensProvider.of(compact)
    Column(
        modifier = modifier.offset(x = tokens.offsetX, y = tokens.offsetY),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = prev,
            fontSize = tokens.secFont,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground.copy(alpha = 0.18f),
            modifier = Modifier.padding(bottom = if (compact) 1.sdp else 2.sdp)
        )
        Text(
            text = current,
            fontSize = tokens.secFont,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )
        Text(
            text = next,
            fontSize = tokens.secFont,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground.copy(alpha = 0.12f),
            modifier = Modifier
                .padding(top = if (compact) 3.sdp else 4.sdp)
                .graphicsLayer {
                    scaleY = -1f
                    translationY = 8f
                    alpha = 0.5f
                }
        )
    }
}
