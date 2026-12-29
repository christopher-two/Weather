package org.christophertwo.weather.features.weather.presentation.main.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import network.chaintech.sdpcomposemultiplatform.sdp
import org.christophertwo.weather.features.weather.presentation.main.state.DateState
import org.christophertwo.weather.features.weather.presentation.main.state.SecondsState
import org.christophertwo.weather.features.weather.presentation.main.state.TimeState
import org.christophertwo.weather.features.weather.presentation.main.style.SizeTokensProvider

@Composable
fun ClockRow(
    timeState: TimeState,
    dateState: DateState,
    secondsState: SecondsState,
    isLoading: Boolean = false,
    error: String? = null,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    if (error != null) {
        Box(modifier = modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Text(text = error, color = colorScheme.error)
        }
        return
    }

    if (timeState.isEmpty && dateState.isEmpty && secondsState.isEmpty) {
        Box(modifier = modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Text(
                text = "No hay datos de hora disponibles",
                color = colorScheme.onBackground.copy(alpha = 0.6f)
            )
        }
        return
    }

    val tokens = SizeTokensProvider.of(compact)

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (isLoading) {
            Column(horizontalAlignment = Alignment.Start) {
                Box(
                    modifier = Modifier
                        .height(tokens.bigBoxH)
                        .width(tokens.bigBoxW)
                        .background(colorScheme.onBackground.copy(alpha = 0.12f))
                )
                Spacer(modifier = Modifier.height(tokens.spacerSmall))
                Box(
                    modifier = Modifier
                        .height(tokens.bigBoxH)
                        .width(tokens.bigBoxW)
                        .background(colorScheme.onBackground.copy(alpha = 0.12f))
                )
            }
            Spacer(modifier = Modifier.width(tokens.spacerMedium))
            Column(horizontalAlignment = Alignment.Start) {
                Box(
                    modifier = Modifier
                        .height(tokens.smallH)
                        .width(tokens.smallW1)
                        .background(colorScheme.onBackground.copy(alpha = 0.12f))
                )
                Spacer(modifier = Modifier.height(tokens.spacerSmall))
                Box(
                    modifier = Modifier
                        .height(tokens.smallH)
                        .width(tokens.smallW2)
                        .background(colorScheme.onBackground.copy(alpha = 0.12f))
                )
                Spacer(modifier = Modifier.height(tokens.spacerSmall))
                Column(modifier = Modifier.offset(x = tokens.offsetX, y = tokens.offsetY)) {
                    Box(
                        modifier = Modifier
                            .height(if (compact) tokens.smallH * 0.75f else tokens.smallH)
                            .width(if (compact) tokens.smallW1 * 0.4f else tokens.smallW1 * 0.4f)
                            .background(colorScheme.onBackground.copy(alpha = 0.08f))
                    )
                    Spacer(modifier = Modifier.height(4.sdp))
                    Box(
                        modifier = Modifier
                            .height(if (compact) tokens.smallH * 0.75f else tokens.smallH)
                            .width(if (compact) tokens.smallW1 * 0.4f else tokens.smallW1 * 0.4f)
                            .background(colorScheme.onBackground.copy(alpha = 0.12f))
                    )
                }
            }
        } else {
            if (timeState.isEmpty) {
                Column(horizontalAlignment = Alignment.Start) {
                    Text(
                        text = "--",
                        fontSize = tokens.timeFont,
                        fontWeight = FontWeight.Bold,
                        color = colorScheme.onBackground.copy(alpha = 0.4f)
                    )
                    Text(
                        text = "--",
                        fontSize = tokens.timeFont,
                        fontWeight = FontWeight.Bold,
                        color = colorScheme.onBackground.copy(alpha = 0.4f)
                    )
                }
            } else {
                TimeColumn(hours = timeState.hours, minutes = timeState.minutes, compact = compact)
            }

            Spacer(modifier = Modifier.width(tokens.spacerMedium))

            if (dateState.isEmpty && secondsState.isEmpty) {
                Column(horizontalAlignment = Alignment.Start) {
                    Text(
                        text = "--",
                        fontSize = tokens.dateFont,
                        fontWeight = FontWeight.Medium,
                        color = colorScheme.onBackground.copy(alpha = 0.4f)
                    )
                }
            } else {
                DateColumn(
                    day = if (dateState.isEmpty) "--" else dateState.day,
                    date = if (dateState.isEmpty) "--" else dateState.date,
                    secondsPrev = if (secondsState.isEmpty) "--" else secondsState.prev,
                    secondsCurr = if (secondsState.isEmpty) "--" else secondsState.current,
                    secondsNext = if (secondsState.isEmpty) "--" else secondsState.next,
                    compact = compact
                )
            }
        }
    }
}
