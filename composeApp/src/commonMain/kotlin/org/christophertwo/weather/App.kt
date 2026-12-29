package org.christophertwo.weather

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import org.christophertwo.weather.di.DataModule
import org.christophertwo.weather.di.DomainModule
import org.christophertwo.weather.di.ViewModelModule
import org.christophertwo.weather.presentation.navigation.NavigationApp
import org.christophertwo.weather.presentation.theme.WeatherTheme
import org.koin.core.context.startKoin

@Composable
@Preview
fun App() {
    startKoin {
        modules(listOf(DataModule.module, DomainModule.module, ViewModelModule.module))
    }

    WeatherTheme {
        val navController = rememberNavController()
        NavigationApp(
            navController = navController
        )
    }
}
