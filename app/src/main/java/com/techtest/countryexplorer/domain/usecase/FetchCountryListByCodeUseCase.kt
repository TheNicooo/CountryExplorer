package com.techtest.countryexplorer.domain.usecase

import com.techtest.countryexplorer.domain.repository.country.CountryRepository
import jakarta.inject.Inject

class FetchCountryListByCodeUseCase @Inject constructor(
    private val countryRepository: CountryRepository
) {

    operator fun invoke(
        code: String
    ) = countryRepository.fetchByCode(
        code
    )
}