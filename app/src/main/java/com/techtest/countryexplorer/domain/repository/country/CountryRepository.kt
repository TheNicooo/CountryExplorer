package com.techtest.countryexplorer.domain.repository.country

import com.techtest.countryexplorer.domain.model.CountryModel
import kotlinx.coroutines.flow.Flow

interface CountryRepository {

    fun fetchAll(): Flow<Result<List<CountryModel>>>

    fun fetchByCode(
        code: String
    ): Flow<Result<List<CountryModel>>>

    fun fetchById(
        countryId: String
    ): Flow<Result<CountryModel?>>
}