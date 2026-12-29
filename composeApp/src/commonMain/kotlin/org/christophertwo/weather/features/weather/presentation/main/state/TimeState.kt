package org.christophertwo.weather.features.weather.presentation.main.state

data class TimeState(
    val hours: String = "08",
    val minutes: String = "40",
    val isLoading: Boolean = false,
    val isEmpty: Boolean = false,
    val error: String? = null
)
