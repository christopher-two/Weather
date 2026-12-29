package org.christophertwo.weather.features.weather.data.repository

import org.christophertwo.weather.features.weather.data.remote.OpenWeatherApi
import org.christophertwo.weather.features.weather.data.remote.mapper.WeatherResponseMapper
import org.christophertwo.weather.features.weather.domain.model.Weather
import org.christophertwo.weather.features.weather.domain.repository.WeatherRepository

class WeatherRepositoryImpl(
    private val api: OpenWeatherApi,
    private val mapper: WeatherResponseMapper
) : WeatherRepository {

    override suspend fun fetchWeatherByCity(city: String): Result<Weather> {
        return try {
            val response = api.fetchWeatherByCity(city)
            Result.success(mapper.map(response))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
