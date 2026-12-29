package org.christophertwo.weather.features.weather.presentation.main.state

data class CitySearchState(
    val isVisible: Boolean = false,
    val query: String = ""
)
