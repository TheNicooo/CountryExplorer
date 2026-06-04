package com.techtest.countryexplorer.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.techtest.countryexplorer.ui.screens.list.CountryListScreen
import com.techtest.countryexplorer.ui.screens.welcome.WelcomeScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {
        composable("welcome") {
            WelcomeScreen(
                onStartClick = {
                    navController.navigate("list") {
                        popUpTo("welcome") { inclusive = true }
                    }
                }
            )
        }

        composable("list") {
            CountryListScreen(
                onCountryClick = { country ->
                }
            )
        }
    }
}