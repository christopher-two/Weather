package org.christophertwo.weather.features.weather.presentation.main.state

data class MainState(
    val time: TimeState = TimeState(),
    val date: DateState = DateState(),
    val seconds: SecondsState = SecondsState(),
    val city: CityState = CityState(),
    val sun: SunState = SunState(),
    val weather: WeatherState = WeatherState(),
    val citySearch: CitySearchState = CitySearchState(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val backgroundColor: Long? = null
)
