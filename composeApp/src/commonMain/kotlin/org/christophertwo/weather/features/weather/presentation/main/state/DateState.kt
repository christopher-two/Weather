package org.christophertwo.weather.features.weather.presentation.main.state

data class DateState(
    val day: String = "Thu,",
    val date: String = "20 Mar",
    val isLoading: Boolean = false,
    val isEmpty: Boolean = false,
    val error: String? = null
)
