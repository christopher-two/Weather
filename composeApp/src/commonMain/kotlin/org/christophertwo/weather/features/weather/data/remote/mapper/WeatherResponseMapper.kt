package org.christophertwo.weather.features.weather.data.remote.mapper

import org.christophertwo.weather.features.weather.data.remote.dto.OpenWeatherResponse
import org.christophertwo.weather.features.weather.domain.model.Weather

class WeatherResponseMapper {
    fun map(response: OpenWeatherResponse): Weather {
        val description = response.weather.firstOrNull()?.description
        return Weather(
            city = response.name ?: "",
            country = response.sys?.country,
            temperature = response.main?.temp,
            description = description,
            humidity = response.main?.humidity,
            pressure = response.main?.pressure,
            windSpeed = response.wind?.speed,
            timezoneOffsetSeconds = response.timezone,
            timestampUtcSeconds = response.dt
        )
    }
}
