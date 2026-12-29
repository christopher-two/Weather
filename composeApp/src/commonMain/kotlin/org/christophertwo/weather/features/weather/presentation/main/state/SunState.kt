package org.christophertwo.weather.features.weather.presentation.main.state

data class SunState(
    val info: String = "Sun · 10h 06m",
    val range: String = "07:12 - 17:17",
    val isLoading: Boolean = false,
    val isEmpty: Boolean = false,
    val error: String? = null
)
