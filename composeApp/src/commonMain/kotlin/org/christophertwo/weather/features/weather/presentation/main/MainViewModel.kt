package org.christophertwo.weather.features.weather.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.datetime.TimeZone
import kotlinx.datetime.TimeZoneContext
import kotlinx.datetime.number
import kotlinx.datetime.toLocalDateTime
import org.christophertwo.weather.features.weather.domain.model.Weather
import org.christophertwo.weather.features.weather.domain.usecase.FetchWeatherUseCase
import org.christophertwo.weather.features.weather.presentation.main.intent.DismissCitySearchIntent
import org.christophertwo.weather.features.weather.presentation.main.intent.FetchWeatherIntent
import org.christophertwo.weather.features.weather.presentation.main.intent.MainIntent
import org.christophertwo.weather.features.weather.presentation.main.intent.OpenCitySearchIntent
import org.christophertwo.weather.features.weather.presentation.main.intent.RefreshWeatherIntent
import org.christophertwo.weather.features.weather.presentation.main.intent.SubmitCitySearchIntent
import org.christophertwo.weather.features.weather.presentation.main.intent.UpdateCityQueryIntent
import org.christophertwo.weather.features.weather.presentation.main.state.MainState
import kotlin.time.Clock
import kotlin.time.Instant

class MainViewModel(
    private val fetchWeatherUseCase: FetchWeatherUseCase
) : ViewModel() {

    private var hasLoadedInitialData = false
    private var timezoneOffsetSeconds: Int? = null

    private val daysOfWeek = listOf("Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom")
    private val monthsOfYear = listOf(
        "Ene", "Feb", "Mar", "Abr", "May", "Jun",
        "Jul", "Ago", "Sep", "Oct", "Nov", "Dic"
    )

    private val _state = MutableStateFlow(MainState())
    val state: StateFlow<MainState> = _state
        .onStart {
            if (!hasLoadedInitialData) {
                val defaultCity = _state.value.city.text.substringBefore(",").trim()
                onIntent(FetchWeatherIntent(defaultCity))
                hasLoadedInitialData = true
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = MainState()
        )

    init {
        startClock()
    }

    fun onIntent(intent: MainIntent) {
        when (intent) {
            is FetchWeatherIntent -> fetchWeather(intent.city)
            RefreshWeatherIntent -> {
                val currentCity = _state.value.city.text.substringBefore(",").trim()
                fetchWeather(currentCity)
            }
            OpenCitySearchIntent -> openCitySearch()
            DismissCitySearchIntent -> dismissCitySearch()
            is UpdateCityQueryIntent -> updateCityQuery(intent.query)
            is SubmitCitySearchIntent -> submitCitySearch(intent.city)
        }
    }

    private fun openCitySearch() {
        _state.value = _state.value.copy(
            citySearch = _state.value.citySearch.copy(isVisible = true, query = "")
        )
    }

    private fun dismissCitySearch() {
        _state.value = _state.value.copy(
            citySearch = _state.value.citySearch.copy(isVisible = false, query = "")
        )
    }

    private fun updateCityQuery(query: String) {
        _state.value = _state.value.copy(
            citySearch = _state.value.citySearch.copy(query = query)
        )
    }

    private fun submitCitySearch(rawCity: String) {
        val city = rawCity.trim()
        if (city.isEmpty()) return

        _state.value = _state.value.copy(
            citySearch = _state.value.citySearch.copy(isVisible = false, query = "")
        )
        fetchWeather(city)
    }

    private fun startClock() {
        viewModelScope.launch {
            updateClockValues()

            while (isActive) {
                val nowMillis = Clock.System.now().toEpochMilliseconds()
                val delayMillis = 1000L - (nowMillis % 1000L)
                delay(delayMillis)

                updateClockValues()
            }
        }
    }

    private fun updateClockValues() {
        val nowMillis = Clock.System.now().toEpochMilliseconds()

        val localDateTime = timezoneOffsetSeconds?.let { offset ->
            val nowEpochSeconds = nowMillis / 1000L
            val adjusted = Instant.fromEpochSeconds(nowEpochSeconds + offset.toLong())
            adjusted.toLocalDateTime(TimeZone.UTC)
        } ?: Instant.fromEpochMilliseconds(nowMillis)
            .toLocalDateTime(TimeZoneContext.System.currentTimeZone())

        val hours = localDateTime.hour.toString().padStart(2, '0')
        val minutes = localDateTime.minute.toString().padStart(2, '0')

        val second = localDateTime.second
        val previousSecond = ((second + 59) % 60).toString().padStart(2, '0')
        val currentSecond = second.toString().padStart(2, '0')
        val nextSecond = ((second + 1) % 60).toString().padStart(2, '0')

        val dayName = daysOfWeek[localDateTime.dayOfWeek.ordinal]
        val dateText = "${localDateTime.day} ${monthsOfYear[localDateTime.month.number - 1]}"

        _state.value = _state.value.copy(
            time = _state.value.time.copy(
                hours = hours,
                minutes = minutes,
                isLoading = false,
                isEmpty = false,
                error = null
            ),
            date = _state.value.date.copy(
                day = "$dayName,",
                date = dateText,
                isLoading = false,
                isEmpty = false,
                error = null
            ),
            seconds = _state.value.seconds.copy(
                prev = previousSecond,
                current = currentSecond,
                next = nextSecond,
                isLoading = false,
                isEmpty = false,
                error = null
            )
        )
    }

    private fun formatOffset(offsetSeconds: Int): String {
        val sign = if (offsetSeconds >= 0) "+" else "-"
        val absoluteOffset = kotlin.math.abs(offsetSeconds)
        val hours = (absoluteOffset / 3600).toString().padStart(2, '0')
        val minutes = ((absoluteOffset % 3600) / 60).toString().padStart(2, '0')
        return "$sign$hours:$minutes"
    }

    private fun fetchWeather(city: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(
                isLoading = true,
                error = null,
                city = _state.value.city.copy(isLoading = true, error = null),
                weather = _state.value.weather.copy(isLoading = true, error = null)
            )

            try {
                val result = fetchWeatherUseCase(city)
                result.fold(
                    onSuccess = { weather -> applyWeatherSuccess(weather) },
                    onFailure = { throwable ->
                        applyWeatherFailure(throwable, "Error al obtener el clima")
                    }
                )
            } catch (e: Exception) {
                applyWeatherFailure(e, "Error inesperado")
            }
        }
    }

    private fun applyWeatherSuccess(weather: Weather) {
        val cityText = buildString {
            append(weather.city)
            weather.country?.let { country ->
                if (country.isNotBlank()) append(", ").append(country)
            }
        }
        val temperatureText = weather.temperature?.let { "${it.toInt()}°C" } ?: "--°C"
        val descriptionText = weather.description?.replaceFirstChar {
            if (it.isLowerCase()) it.titlecase() else it.toString()
        }
        val humidityText = weather.humidity?.let { "${it}%" }
        val pressureText = weather.pressure?.let { "${it} hPa" }
        val windText = weather.windSpeed?.let { "${it} m/s" }

        if (weather.timestampUtcSeconds != null && weather.timezoneOffsetSeconds != null) {
            timezoneOffsetSeconds = weather.timezoneOffsetSeconds

            val timeZone = TimeZoneContext.System.get(formatOffset(weather.timezoneOffsetSeconds))
            val localDateTime = Instant.fromEpochSeconds(weather.timestampUtcSeconds)
                .toLocalDateTime(timeZone)

            val hours = localDateTime.hour.toString().padStart(2, '0')
            val minutes = localDateTime.minute.toString().padStart(2, '0')

            val second = localDateTime.second
            val previousSecond = ((second + 59) % 60).toString().padStart(2, '0')
            val currentSecond = second.toString().padStart(2, '0')
            val nextSecond = ((second + 1) % 60).toString().padStart(2, '0')

            val dayName = daysOfWeek[localDateTime.dayOfWeek.ordinal]
            val dateText = "${localDateTime.day} ${monthsOfYear[localDateTime.month.number - 1]}"

            _state.value = _state.value.copy(
                city = _state.value.city.copy(
                    text = if (cityText.isNotBlank()) cityText else _state.value.city.text,
                    isLoading = false,
                    isEmpty = false,
                    error = null
                ),
                weather = _state.value.weather.copy(
                    temperature = temperatureText,
                    description = descriptionText,
                    humidity = humidityText,
                    pressure = pressureText,
                    windSpeed = windText,
                    isLoading = false,
                    isEmpty = false,
                    error = null
                ),
                time = _state.value.time.copy(
                    hours = hours,
                    minutes = minutes,
                    isLoading = false,
                    isEmpty = false,
                    error = null
                ),
                date = _state.value.date.copy(
                    day = "$dayName,",
                    date = dateText,
                    isLoading = false,
                    isEmpty = false,
                    error = null
                ),
                seconds = _state.value.seconds.copy(
                    prev = previousSecond,
                    current = currentSecond,
                    next = nextSecond,
                    isLoading = false,
                    isEmpty = false,
                    error = null
                ),
                isLoading = false,
                error = null
            )
        } else {
            timezoneOffsetSeconds = null

            _state.value = _state.value.copy(
                city = _state.value.city.copy(
                    text = if (cityText.isNotBlank()) cityText else _state.value.city.text,
                    isLoading = false,
                    isEmpty = false,
                    error = null
                ),
                weather = _state.value.weather.copy(
                    temperature = temperatureText,
                    description = descriptionText,
                    humidity = humidityText,
                    pressure = pressureText,
                    windSpeed = windText,
                    isLoading = false,
                    isEmpty = false,
                    error = null
                ),
                isLoading = false,
                error = null
            )
        }
    }

    private fun applyWeatherFailure(throwable: Throwable, fallbackMessage: String) {
        _state.value = _state.value.copy(
            isLoading = false,
            error = throwable.message ?: fallbackMessage,
            city = _state.value.city.copy(isLoading = false, error = throwable.message),
            weather = _state.value.weather.copy(
                isLoading = false,
                isEmpty = true,
                error = throwable.message
            )
        )
    }
}
