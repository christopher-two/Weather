package org.christophertwo.weather.features.weather.presentation.main.state

data class WeatherState(
    val temperature: String = "--°C",
    val description: String? = null,
    val humidity: String? = null,
    val pressure: String? = null,
    val windSpeed: String? = null,
    val isLoading: Boolean = false,
    val isEmpty: Boolean = true,
    val error: String? = null
)
