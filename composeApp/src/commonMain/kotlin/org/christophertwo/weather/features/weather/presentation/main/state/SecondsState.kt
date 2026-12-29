package org.christophertwo.weather.features.weather.presentation.main.state

data class SecondsState(
    val prev: String = "14",
    val current: String = "15",
    val next: String = "16",
    val isLoading: Boolean = false,
    val isEmpty: Boolean = false,
    val error: String? = null
)
