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
fun DateColumn(
    day: String,
    date: String,
    secondsPrev: String,
    secondsCurr: String,
    secondsNext: String,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.Start
    ) {
        val tokens = SizeTokensProvider.of(compact)
        Text(
            text = day,
            fontSize = tokens.dateFont,
            fontWeight = FontWeight.Medium,
            color = colorScheme.onBackground
        )
        Text(
            text = date,
            fontSize = tokens.dateFont,
            fontWeight = FontWeight.Medium,
            color = colorScheme.onBackground
        )
        SecondsStack(prev = secondsPrev, current = secondsCurr, next = secondsNext, compact = compact)
    }
}
