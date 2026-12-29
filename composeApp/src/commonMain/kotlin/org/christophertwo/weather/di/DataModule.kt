package org.christophertwo.weather.di

import io.ktor.client.HttpClient
import org.christophertwo.weather.features.weather.data.remote.HttpClientFactory
import org.christophertwo.weather.features.weather.data.remote.OpenWeatherApi
import org.christophertwo.weather.features.weather.data.remote.mapper.WeatherResponseMapper
import org.christophertwo.weather.features.weather.data.repository.WeatherRepositoryImpl
import org.christophertwo.weather.features.weather.domain.repository.WeatherRepository
import org.koin.core.module.Module
import org.koin.dsl.module

object DataModule {
    val module: Module = module {
        single<HttpClient> { HttpClientFactory().create() }
        single { OpenWeatherApi(get()) }
        single { WeatherResponseMapper() }
        single<WeatherRepository> { WeatherRepositoryImpl(get(), get()) }
    }
}
