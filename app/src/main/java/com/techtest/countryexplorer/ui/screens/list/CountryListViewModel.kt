package com.techtest.countryexplorer.ui.screens.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techtest.countryexplorer.domain.usecase.FetchCountryListByCodeUseCase
import com.techtest.countryexplorer.domain.usecase.FetchCountryListUseCase
import com.techtest.countryexplorer.ui.di.IoDispatcher
import com.techtest.countryexplorer.ui.utils.failure
import com.techtest.countryexplorer.ui.utils.launchIn
import com.techtest.countryexplorer.ui.utils.start
import com.techtest.countryexplorer.ui.utils.success
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow

@HiltViewModel
class CountryListViewModel @Inject constructor(
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
    private val fetchCountryListUseCase: FetchCountryListUseCase,
    private val fetchCountryListByCodeUseCase: FetchCountryListByCodeUseCase,
): ViewModel() {

    private val _state = MutableStateFlow<CountryListState>(CountryListState.Loading)
    val state: StateFlow<CountryListState> = _state.asStateFlow()

    private val _event = Channel<CountryListEvent>()
    val event = _event.receiveAsFlow()

    init {
        handleAction(CountryListAction.LoadCountries)
    }

    fun handleAction(action: CountryListAction) {
        when (action) {
            is CountryListAction.LoadCountries -> loadCountries()
            is CountryListAction.SearchQueryChanged -> onSearchQueryChanged(action.query)
            is CountryListAction.RegionSelected -> onRegionSelected(action.region)
        }
    }

    private fun loadCountries() {
        fetchCountryListUseCase.invoke().start {
            _state.value = CountryListState.Loading
        }.success { countries ->
            _state.value = CountryListState.Success(
                countries = countries,
                filteredCountries = countries.sortedBy { it.region }
            )
        }.failure { exception ->
            val errorMessage = exception.message ?: "Unknown error"
            _state.value = CountryListState.Error(errorMessage)
            _event.send(CountryListEvent.ShowError(errorMessage))
        }.launchIn(viewModelScope, ioDispatcher)
    }

    private fun onSearchQueryChanged(query: String) {
        val currentState = _state.value
        if (currentState is CountryListState.Success) {
            _state.value = currentState.copy(searchQuery = query)
            applyFilters()
        }
    }

    private fun onRegionSelected(region: String) {
        val currentState = _state.value
        if (currentState is CountryListState.Success) {
            _state.value = currentState.copy(selectedRegion = region)
            applyFilters()
        }
    }

    private fun applyFilters() {
        val currentState = _state.value as? CountryListState.Success ?: return
        var result = currentState.countries
        if (currentState.selectedRegion != "All") {
            result = result.filter { it.region == currentState.selectedRegion }
        }
        if (currentState.searchQuery.isNotEmpty()) {
            result = result.filter {
                it.region.contains(currentState.searchQuery, ignoreCase = true)
            }
        }
        result = result.sortedBy { it.region }
        _state.value = currentState.copy(filteredCountries = result)
    }
}