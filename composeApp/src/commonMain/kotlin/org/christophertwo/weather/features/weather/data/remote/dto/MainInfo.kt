package org.christophertwo.weather.features.weather.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class MainInfo(
    val temp: Double? = null,
    val humidity: Int? = null,
    val pressure: Int? = null
)
