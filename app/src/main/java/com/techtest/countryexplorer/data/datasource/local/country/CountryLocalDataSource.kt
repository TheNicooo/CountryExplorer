package com.techtest.countryexplorer.data.datasource.local.country

import com.techtest.countryexplorer.data.database.entity.CountryEntity

interface CountryLocalDataSource {

    suspend fun getAllCountries(): List<CountryEntity>

    suspend fun getCountryById(
        countryId: String
    ): CountryEntity?

    suspend fun saveCountries(
        countries: List<CountryEntity>
    )

    suspend fun saveCountry(
        country: CountryEntity
    )

    suspend fun clearCountries()
}