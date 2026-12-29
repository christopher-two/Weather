package org.christophertwo.weather.features.weather.presentation.main.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import org.christophertwo.weather.features.weather.presentation.main.style.SizeTokensProvider

@Composable
fun TimeColumn(
    hours: String,
    minutes: String,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.Start
    ) {
        val tokens = SizeTokensProvider.of(compact)
        Text(
            text = hours,
            fontSize = tokens.timeFont,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground,
            lineHeight = tokens.timeLine
        )
        Text(
            text = minutes,
            fontSize = tokens.timeFont,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground,
            lineHeight = tokens.timeLine
        )
    }
}
