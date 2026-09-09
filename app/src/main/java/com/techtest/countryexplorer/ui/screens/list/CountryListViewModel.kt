package com.techtest.countryexplorer.ui.screens.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techtest.countryexplorer.data.api.CountryApiService
import com.techtest.countryexplorer.data.model.CountryDto
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CountryListViewModel @Inject constructor(
    private val api: CountryApiService
) : ViewModel() {

    private val _countries = MutableStateFlow<List<CountryDto>>(emptyList())

    private val _filteredCountries = MutableStateFlow<List<CountryDto>>(emptyList())
    val filteredCountries: StateFlow<List<CountryDto>> = _filteredCountries

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _selectedRegion = MutableStateFlow("All")
    val selectedRegion: StateFlow<String> = _selectedRegion

    init {
        loadCountries()
    }

    fun loadCountries() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = api.getAllCountries()
                _countries.value = result
                applyFilters()
            } catch (e: Exception) {
                _error.value = "Error al cargar países: ${e.message}"
            } finally {
                _isLoading.value = false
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
        var result = _countries.value

        if (_selectedRegion.value != "All") {
            result = result.filter { it.region == _selectedRegion.value }
        }

        if (_searchQuery.value.isNotEmpty()) {
            result = result.filter {
                it.name?.contains(_searchQuery.value) == true
            }
        }

        result = result.sortedBy { it.name }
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