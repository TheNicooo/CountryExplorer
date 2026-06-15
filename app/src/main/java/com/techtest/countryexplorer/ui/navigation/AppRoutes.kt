package com.techtest.countryexplorer.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface AppRoutes: NavKey {

    @Serializable
    data object WelcomeScreen: AppRoutes

    @Serializable
    data object CountryListScreen: AppRoutes

    @Serializable
    data class CountryDetailScreen(
        val countryId: String
    ): AppRoutes
}