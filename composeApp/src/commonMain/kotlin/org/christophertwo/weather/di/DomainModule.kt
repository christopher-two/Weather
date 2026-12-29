package org.christophertwo.weather.di

import org.christophertwo.weather.features.weather.domain.usecase.FetchWeatherUseCase
import org.koin.core.module.Module
import org.koin.dsl.module

object DomainModule {
    val module: Module = module {
        single { FetchWeatherUseCase(get()) }
    }
}
