package org.christophertwo.weather.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import org.christophertwo.weather.core.navigation.RoutesApp
import org.christophertwo.weather.features.weather.presentation.main.MainScreen

@Composable
fun NavigationApp(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = RoutesApp.MAIN
    ) {
        composable(RoutesApp.MAIN) {
            MainScreen()
        }
    }
}
