package org.christophertwo.weather.features.weather.domain.usecase

import org.christophertwo.weather.features.weather.domain.model.Weather
import org.christophertwo.weather.features.weather.domain.repository.WeatherRepository

class FetchWeatherUseCase(
    private val weatherRepository: WeatherRepository
) {
    suspend operator fun invoke(city: String): Result<Weather> {
        return weatherRepository.fetchWeatherByCity(city)
    }
}
