package com.techtest.countryexplorer.data.datasource.remote.country

import com.techtest.countryexplorer.data.network.dto.CountryDto
import com.techtest.countryexplorer.data.network.api.CountryApiService
import jakarta.inject.Inject

class CountryRemoteDataSourceImpl @Inject constructor(
    private val apiService: CountryApiService
): CountryRemoteDataSource {

    override suspend fun getCountryList(): List<CountryDto> {
        return apiService.getAllCountries().data.objects.orEmpty()
    }

    override suspend fun getCountriesByCode(
        code: String
    ): List<CountryDto>? {
        return apiService.getCountriesByCode(
            code
        ).data.objects
    }

    override suspend fun getCountryById(
        countryId: String
    ): CountryDto? {
        return apiService.getCountryById(countryId).data.objects
    }
}