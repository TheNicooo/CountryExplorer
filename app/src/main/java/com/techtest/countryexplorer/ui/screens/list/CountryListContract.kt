package com.techtest.countryexplorer.ui.screens.list

import com.techtest.countryexplorer.domain.model.CountryModel

sealed class CountryListState {
    data object Loading: CountryListState()
    data class Success(
        val countries: List<CountryModel>
    ): CountryListState()
    data class Error(
        val errorMessage: String? = null
    ): CountryListState()

    val filterCountries: List<CountryModel> = emptyList()
}