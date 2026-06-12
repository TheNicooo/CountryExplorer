package com.techtest.countryexplorer.ui.screens.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techtest.countryexplorer.data.model.CountryDto
import com.techtest.countryexplorer.data.network.RetrofitInstance
import com.techtest.countryexplorer.domain.usecase.FetchCountryListByCodeUseCase
import com.techtest.countryexplorer.domain.usecase.FetchCountryListUseCase
import com.techtest.countryexplorer.ui.utils.start
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CountryListViewModel(
    private val fetchCountryListUseCase: FetchCountryListUseCase,
    private val fetchCountryListByCodeUseCase: FetchCountryListByCodeUseCase,
): ViewModel() {

    private val _countryListState = MutableStateFlow<CountryListState>(CountryListState.Loading)

    private val _filteredCountries = MutableStateFlow<List<CountryDto>>(emptyList())
    val filteredCountries: StateFlow<List<CountryDto>> = _filteredCountries

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _selectedRegion = MutableStateFlow("All")
    val selectedRegion: StateFlow<String> = _selectedRegion

    init {
        loadCountries()
    }

    fun loadCountries() {
        viewModelScope.launch {
            val result = fetchCountryListUseCase.invoke()
            when(result) {
                is Result.Success -> {
                    _countryListState.value = CountryListState.Success(result.data)
                    _filteredCountries.value = result.data
                }
                is Result.Error -> {
                    _countryListState.value = CountryListState.Error(result.exception)
                }
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        applyFilters()
    }

    fun onRegionSelected(region: String) {
        _selectedRegion.value = region
        applyFilters()
    }

    private fun applyFilters() {
        var result = _filteredCountries.value

        if (_selectedRegion.value != "All") {
            result = result.filter { it.region == _selectedRegion.value }
        }

        if (_searchQuery.value.isNotEmpty()) {
            result = result.filter {
                it.name?.common?.contains(_searchQuery.value) == true
            }
        }

        result = result.sortedBy { it.name?.common }
        _filteredCountries.value = result
    }

    fun formatPopulation(population: Long?): String {
        if (population == null) return "N/A"
        return when {
            population >= 1_000_000_000 -> String.format("%.1fB", population / 1_000_000_000.0)
            population >= 1_000_000 -> String.format("%.1fM", population / 1_000_000.0)
            population >= 1_000 -> String.format("%.1fK", population / 1_000.0)
            else -> population.toString()
        }
    }

    fun getRegions(): List<String> {
        return listOf("All", "Africa", "Americas", "Asia", "Europe", "Oceania")
    }
}