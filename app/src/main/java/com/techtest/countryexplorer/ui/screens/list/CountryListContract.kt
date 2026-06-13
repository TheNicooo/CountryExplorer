package com.techtest.countryexplorer.ui.screens.list

import com.techtest.countryexplorer.domain.model.CountryModel

object CountryListConfig {
    const val REGION_ALL = "All"
    const val DEFAULT_EMPTY_STRING = ""
    val REGIONS_LIST = listOf(REGION_ALL, "Africa", "Americas", "Asia", "Europe", "Oceania")
}

sealed class CountryListState {
    data object Loading : CountryListState()

    data class Success(
        val countries: List<CountryModel>,
        val filteredCountries: List<CountryModel> = emptyList(),
        val searchQuery: String = CountryListConfig.DEFAULT_EMPTY_STRING,
        val selectedRegion: String = CountryListConfig.REGION_ALL,
        val regions: List<String> = CountryListConfig.REGIONS_LIST
    ) : CountryListState()

    data class Error(
        val errorMessage: String? = null
    ) : CountryListState()
}

sealed interface CountryListAction {
    data object LoadCountries : CountryListAction
    data class SearchQueryChanged(val query: String) : CountryListAction
    data class RegionSelected(val region: String) : CountryListAction
}

sealed interface CountryListEvent {
    data class ShowError(val message: String) : CountryListEvent
}