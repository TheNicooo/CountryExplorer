package com.techtest.countryexplorer.data.datasource.local.country

import com.techtest.countryexplorer.data.database.dao.CountryDao
import com.techtest.countryexplorer.data.database.entity.CountryEntity
import jakarta.inject.Inject

class CountryLocalDataSourceImpl @Inject constructor(
    private val countryDao: CountryDao
) : CountryLocalDataSource {

    override suspend fun getAllCountries(): List<CountryEntity> {
        return countryDao.getAllCountries()
    }

    override suspend fun getCountryById(countryId: String): CountryEntity? {
        return countryDao.getCountryById(countryId)
    }

    override suspend fun saveCountries(countries: List<CountryEntity>) {
        countryDao.insertCountries(countries)
    }

    override suspend fun saveCountry(country: CountryEntity) {
        countryDao.insertCountry(country)
    }

    override suspend fun clearCountries() {
        countryDao.deleteAllCountries()
    }
}