package com.techtest.countryexplorer.ui.navigation

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.techtest.countryexplorer.ui.components.SnackBarComponent
import com.techtest.countryexplorer.ui.screens.detail.CountryDetailScreen
import com.techtest.countryexplorer.ui.screens.list.CountryListScreen
import com.techtest.countryexplorer.ui.screens.welcome.WelcomeScreen

@Composable
fun AppNavigation(
    snackbarHostState: SnackbarHostState
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackBarComponent(snackbarHostState) },
        content = { innerPadding ->
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .consumeWindowInsets(innerPadding),
                color = MaterialTheme.colorScheme.background
            ) {
                BodyCompose(
                    snackbarHostState = snackbarHostState,
                )
            }
        }
    )
}

@Composable
private fun BodyCompose(
    snackbarHostState: SnackbarHostState
) {
    val backStack = rememberNavBackStack(
        AppRoutes.WelcomeScreen
    )
    NavDisplay(
        backStack = backStack,
        onBack = {
            backStack.removeLastOrNull()
        },
        entryProvider = entryProvider {
            entry<AppRoutes.WelcomeScreen> {
                WelcomeScreen(
                    onStartClick = {
                        backStack.removeLastOrNull()
                        backStack.add(AppRoutes.CountryListScreen)
                    }
                )
            }
            entry<AppRoutes.CountryListScreen> {
                CountryListScreen(
                    snackbarHostState = snackbarHostState,
                    onNavigateToDetail = { countryId ->
                        backStack.add(AppRoutes.CountryDetailScreen(countryId = countryId))
                    }
                )
            }
            entry<AppRoutes.CountryDetailScreen> { entry ->
                val countryId = entry.countryId
                CountryDetailScreen(
                    snackbarHostState = snackbarHostState,
                    countryId = countryId,
                    onNavigateBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }
        }
    )
}