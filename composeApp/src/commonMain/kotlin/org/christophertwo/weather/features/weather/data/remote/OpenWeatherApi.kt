package org.christophertwo.weather.features.weather.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import org.christophertwo.weather.features.weather.data.remote.dto.OpenWeatherResponse

class OpenWeatherApi(
    private val client: HttpClient
) {
    private val apiKey = "b82c388a025d1667eac5d505c7c37b22"
    private val baseUrl = "https://api.openweathermap.org/data/2.5/weather"

    suspend fun fetchWeatherByCity(city: String): OpenWeatherResponse {
        return client.get(baseUrl) {
            parameter("q", city)
            parameter("appid", apiKey)
            parameter("units", "metric")
            parameter("lang", "es")
        }.body()
    }
}
