package org.christophertwo.weather.features.weather.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class WeatherInfo(val description: String? = null)
