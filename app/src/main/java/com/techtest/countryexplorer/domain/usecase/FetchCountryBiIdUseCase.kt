package com.techtest.countryexplorer.domain.usecase

import com.techtest.countryexplorer.domain.repository.country.CountryRepository

class FetchCountryBiIdUseCase(
    private val countryRepository: CountryRepository
) {

    operator fun invoke(
        countryId: String
    ) = countryRepository.fetchById(
        countryId
    )
}