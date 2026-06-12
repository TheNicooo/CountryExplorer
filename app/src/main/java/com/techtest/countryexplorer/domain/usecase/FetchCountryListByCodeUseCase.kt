package com.techtest.countryexplorer.domain.usecase

import com.techtest.countryexplorer.domain.repository.country.CountryRepository

class FetchCountryListByCodeUseCase(
    private val countryRepository: CountryRepository
) {

    operator fun invoke(
        code: String
    ) = countryRepository.fetchByCode(
        code
    )
}