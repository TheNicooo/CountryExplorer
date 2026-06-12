package com.techtest.countryexplorer.data.datasource.remote.country

import com.techtest.countryexplorer.data.model.CountryDto

interface CountryRemoteDataSource {

    suspend fun getCountryList(): List<CountryDto>

    suspend fun getCountriesByCode(
        code: String
    ): List<CountryDto>

    suspend fun getCountryById(
        countryId: String
    ): CountryDto?
}