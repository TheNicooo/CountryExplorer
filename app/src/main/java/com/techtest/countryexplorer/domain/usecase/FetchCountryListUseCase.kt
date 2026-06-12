package com.techtest.countryexplorer.domain.usecase

import com.techtest.countryexplorer.domain.repository.country.CountryRepository

class FetchCountryListUseCase(
    private val countryRepository: CountryRepository
) {

    operator fun invoke() =
        countryRepository.fetchAll()
}
