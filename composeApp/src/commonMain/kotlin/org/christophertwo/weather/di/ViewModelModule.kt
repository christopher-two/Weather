package org.christophertwo.weather.di

import org.christophertwo.weather.features.weather.presentation.main.MainViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

object ViewModelModule {
    val module: Module = module {
        viewModelOf(::MainViewModel)
    }
}
