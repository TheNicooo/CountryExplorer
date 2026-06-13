package com.techtest.countryexplorer.data.datasource.remote.country

import com.techtest.countryexplorer.data.network.dto.CountryDto
import com.techtest.countryexplorer.data.network.RetrofitInstance

class CountryRemoteDataSourceImpl(
    private val retrofit: RetrofitInstance
): CountryRemoteDataSource {

    override suspend fun getCountryList(): List<CountryDto> {
        return retrofit.api.getAllCountries()
    }

    override suspend fun getCountriesByCode(
        code: String
    ): List<CountryDto> {
        return retrofit.api.getCountriesByCode(
            code
        )
    }

    override suspend fun getCountryById(
        countryId: String
    ): CountryDto? {
        return retrofit.api.getCountryById(countryId)
    }
}