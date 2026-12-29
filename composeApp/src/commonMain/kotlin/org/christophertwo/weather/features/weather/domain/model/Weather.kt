package org.christophertwo.weather.features.weather.domain.model

data class Weather(
    val city: String,
    val country: String?,
    val temperature: Double?,
    val description: String?,
    val humidity: Int?,
    val pressure: Int?,
    val windSpeed: Double?,
    val timezoneOffsetSeconds: Int? = null,
    val timestampUtcSeconds: Long? = null
)
