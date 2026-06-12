package com.techtest.countryexplorer.domain.repository.country

import com.techtest.countryexplorer.data.datasource.remote.country.CountryRemoteDataSource
import com.techtest.countryexplorer.domain.mapper.toDomain
import com.techtest.countryexplorer.domain.model.CountryModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.io.IOException

class CountryRepositoryImpl(
    private val countryRemoteDataSource: CountryRemoteDataSource
): CountryRepository {

    override fun fetchAll() = flow {
        try {
            val countries = countryRemoteDataSource.getCountryList().map {
                it.toDomain()
            }
            emit(value = Result.success(countries))
        } catch (exception: Exception) {
            emit(value = Result.failure(exception))
        } catch (ioException: IOException) {
            emit(value = Result.failure(ioException))
        }
    }

    override fun fetchByCode(
        code: String
    ) = flow {
        try {
            val countries = countryRemoteDataSource.getCountryList().map {
                it.toDomain()
            }
            emit(value = Result.success(countries))
        } catch (exception: Exception) {
            emit(value = Result.failure(exception))
        } catch (ioException: IOException) {
            emit(value = Result.failure(ioException))
        }
    }

    override fun fetchById(countryId: String) = flow {
        try {
            val country = countryRemoteDataSource.getCountryById(countryId)?.toDomain()
            emit(value = Result.success(country))
        } catch (exception: Exception) {
            emit(value = Result.failure(exception))
        } catch (ioException: okio.IOException) {
            emit(value = Result.failure(ioException))
        }
    }
}