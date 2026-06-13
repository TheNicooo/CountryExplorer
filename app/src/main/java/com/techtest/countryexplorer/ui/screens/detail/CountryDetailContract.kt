package com.techtest.countryexplorer.ui.screens.detail

import com.techtest.countryexplorer.domain.model.CountryModel

sealed class CountryDetailState {
    data object Loading : CountryDetailState()
    data class Success(
        val countryDetail: CountryModel,
        val isMapLoaded: Boolean = false
    ) : CountryDetailState()
    data class Error(
        val message: String
    ) : CountryDetailState()
}

sealed interface CountryDetailAction {
    data class LoadCountryDetail(val countryId: String) : CountryDetailAction
    data object RetryLoad : CountryDetailAction
    data object MapInitializationFailed : CountryDetailAction
    data object MapInitializationSuccess : CountryDetailAction
}

sealed interface CountryDetailEvent {
    data class ShowError(val message: String) : CountryDetailEvent
    data object NavigateBack : CountryDetailEvent
}
