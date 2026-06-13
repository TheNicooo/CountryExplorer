package com.techtest.countryexplorer.domain.usecase

import com.techtest.countryexplorer.domain.repository.country.CountryRepository
import jakarta.inject.Inject

class FetchCountryByIdUseCase @Inject constructor(
    private val countryRepository: CountryRepository
) {

    operator fun invoke(
        countryId: String
    ) = countryRepository.fetchById(
        countryId
    )
}