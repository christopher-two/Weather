package org.christophertwo.weather.features.weather.domain.repository

import org.christophertwo.weather.features.weather.domain.model.Weather

interface WeatherRepository {
    suspend fun fetchWeatherByCity(city: String): Result<Weather>
}
