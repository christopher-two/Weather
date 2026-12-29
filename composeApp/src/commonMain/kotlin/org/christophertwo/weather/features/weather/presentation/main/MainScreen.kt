package org.christophertwo.weather.features.weather.presentation.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import network.chaintech.sdpcomposemultiplatform.sdp
import org.christophertwo.weather.features.weather.presentation.main.components.CitySearchDialog
import org.christophertwo.weather.features.weather.presentation.main.intent.DismissCitySearchIntent
import org.christophertwo.weather.features.weather.presentation.main.intent.SubmitCitySearchIntent
import org.christophertwo.weather.features.weather.presentation.main.intent.UpdateCityQueryIntent
import org.christophertwo.weather.features.weather.presentation.main.layouts.MainPortraitLayout
import org.christophertwo.weather.features.weather.presentation.main.layouts.MainWideLayout
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MainScreen(
    viewModel: MainViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Box(modifier = Modifier.fillMaxSize()) {
        BoxWithConstraints {
            val aspect = if (maxHeight > 0.sdp) maxWidth / maxHeight else 1f
            val isWide = aspect >= 1.6f

            if (isWide) {
                MainWideLayout(
                    state = state,
                    onIntent = viewModel::onIntent
                )
            } else {
                MainPortraitLayout(
                    state = state,
                    onIntent = viewModel::onIntent
                )
            }
        }

        if (state.citySearch.isVisible) {
            CitySearchDialog(
                query = state.citySearch.query,
                onQueryChange = { query ->
                    viewModel.onIntent(UpdateCityQueryIntent(query))
                },
                onSubmit = { city ->
                    viewModel.onIntent(SubmitCitySearchIntent(city))
                },
                onDismiss = {
                    viewModel.onIntent(DismissCitySearchIntent)
                }
            )
        }
    }
}
