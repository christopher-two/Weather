package org.christophertwo.weather.features.weather.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class OpenWeatherResponse(
    val name: String? = null,
    val dt: Long? = null,
    val timezone: Int? = null,
    val sys: SysInfo? = null,
    val main: MainInfo? = null,
    val weather: List<WeatherInfo> = emptyList(),
    val wind: WindInfo? = null
)
