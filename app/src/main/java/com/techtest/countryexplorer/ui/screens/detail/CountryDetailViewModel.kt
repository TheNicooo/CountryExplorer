package com.techtest.countryexplorer.ui.screens.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techtest.countryexplorer.domain.usecase.FetchCountryByIdUseCase
import com.techtest.countryexplorer.ui.di.IoDispatcher
import com.techtest.countryexplorer.ui.utils.failure
import com.techtest.countryexplorer.ui.utils.launchIn
import com.techtest.countryexplorer.ui.utils.success
import com.techtest.countryexplorer.util.Constants
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

@HiltViewModel
class CountryDetailViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
    private val fetchCountryByIdUseCase: FetchCountryByIdUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<CountryDetailState>(CountryDetailState.Loading)
    val state: StateFlow<CountryDetailState> = _state.asStateFlow()

    private val _event = Channel<CountryDetailEvent>()
    val event = _event.receiveAsFlow()

    private val countryId: String? = savedStateHandle[Constants.KEY_COUNTRY_ID]

    init {
        countryId?.let { id ->
            handleAction(CountryDetailAction.LoadCountryDetail(id))
        } ?: run {
            _state.value = CountryDetailState.Error(Constants.ERROR_MISSING_ID)
        }
    }

    fun handleAction(action: CountryDetailAction) {
        when (action) {
            is CountryDetailAction.LoadCountryDetail -> loadCountryDetail(action.countryId)
            is CountryDetailAction.RetryLoad -> retryLoad()
            is CountryDetailAction.MapInitializationSuccess -> handleMapSuccess()
            is CountryDetailAction.MapInitializationFailed -> handleMapFailure()
        }
    }

    fun onBackClicked() {
        viewModelScope.launch {
            _event.send(CountryDetailEvent.NavigateBack)
        }
    }

    private fun loadCountryDetail(id: String) {
        _state.value = CountryDetailState.Loading

        fetchCountryByIdUseCase.invoke(id).success { countryModel ->
            if (countryModel != null) {
                _state.value = CountryDetailState.Success(countryDetail = countryModel)
            } else {
                handleFailure(Constants.ERROR_UNKNOWN)
            }
        }.failure { exception ->
            handleFailure(exception.message ?: Constants.ERROR_UNKNOWN)
        }.launchIn(viewModelScope, ioDispatcher)
    }

    private fun retryLoad() {
        countryId?.let { id ->
            loadCountryDetail(id)
        } ?: run {
            _state.value = CountryDetailState.Error(Constants.ERROR_MISSING_ID)
        }
    }

    private fun handleMapSuccess() {
        val currentState = _state.value
        if (currentState is CountryDetailState.Success) {
            _state.value = currentState.copy(isMapLoaded = true)
        }
    }

    private fun handleMapFailure() {
        viewModelScope.launch {
            _event.send(CountryDetailEvent.ShowError(Constants.ERROR_UNKNOWN))
        }
    }

    private fun handleFailure(errorMessage: String) {
        _state.value = CountryDetailState.Error(errorMessage)
        viewModelScope.launch {
            _event.send(CountryDetailEvent.ShowError(errorMessage))
        }
    }
}