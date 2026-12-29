package org.christophertwo.weather.features.weather.presentation.main.state

data class CityState(
    val text: String = "Los Angeles, California, USA",
    val isLoading: Boolean = false,
    val isEmpty: Boolean = false,
    val error: String? = null
)
