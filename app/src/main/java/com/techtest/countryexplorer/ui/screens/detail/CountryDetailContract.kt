package com.techtest.countryexplorer.ui.screens.detail

import com.techtest.countryexplorer.domain.model.CountryModel

sealed class CountryDetailState {
    object Loading : CountryDetailState()
    data class Success(
        val countryDetail: CountryModel
    ) : CountryDetailState()
    data class Error(
        val message: String
    ) : CountryDetailState()
}