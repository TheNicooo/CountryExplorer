package com.techtest.countryexplorer.ui.screens.list

import com.techtest.countryexplorer.domain.model.CountryModel
import com.techtest.countryexplorer.util.Constants

sealed class CountryListState {
    data object Loading : CountryListState()
    data class Success(
        val countries: List<CountryModel>,
        val filteredCountries: List<CountryModel> = emptyList(),
        val searchQuery: String = Constants.DEFAULT_EMPTY_STRING,
        val selectedRegion: String = Constants.REGION_ALL,
        val regions: List<String> = Constants.REGIONS_LIST,
        val isRefreshing: Boolean = false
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
    data class ShowError(
        val message: String
    ) : CountryListEvent
}