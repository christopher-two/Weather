package org.christophertwo.weather.features.weather.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class WindInfo(val speed: Double? = null)
