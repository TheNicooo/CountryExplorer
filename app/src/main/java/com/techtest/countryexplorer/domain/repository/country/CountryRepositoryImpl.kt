package com.techtest.countryexplorer.domain.repository.country

import com.techtest.countryexplorer.data.datasource.local.country.CountryLocalDataSource
import com.techtest.countryexplorer.data.datasource.remote.country.CountryRemoteDataSource
import com.techtest.countryexplorer.domain.mapper.toDomain
import com.techtest.countryexplorer.domain.mapper.toEntity
import com.techtest.countryexplorer.util.Constants
import jakarta.inject.Inject
import kotlinx.coroutines.flow.flow
import java.io.IOException

class CountryRepositoryImpl @Inject constructor(
    private val countryLocalDataSource: CountryLocalDataSource,
    private val countryRemoteDataSource: CountryRemoteDataSource
): CountryRepository {

    override fun fetchAll() = flow {
        try {
            val countries = countryLocalDataSource.getAllCountries().map { it.toDomain() }.ifEmpty {
                val newCountries = countryRemoteDataSource.getCountryList()
                countryLocalDataSource.saveCountries(newCountries.map { it.toEntity() })
                countryLocalDataSource.getAllCountries().map { it.toDomain() }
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
        val result = try {
            countryLocalDataSource.getCountryById(countryId)?.toDomain()?.let { character ->
                Result.success(character)
            } ?: run {
                countryRemoteDataSource.getCountryById(countryId)?.toDomain()?.let { character ->
                    Result.success(character)
                } ?: Result.failure(NoSuchElementException(Constants.COUNTRY_NOT_FOUND))
            }
        } catch (ioException: IOException) {
            Result.failure(ioException)
        } catch (exception: Exception) {
            Result.failure(exception)
        }
        emit(result)
    }
}