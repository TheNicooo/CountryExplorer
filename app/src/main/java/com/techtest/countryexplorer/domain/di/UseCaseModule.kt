package com.techtest.countryexplorer.domain.di

import com.techtest.countryexplorer.domain.repository.country.CountryRepository
import com.techtest.countryexplorer.domain.usecase.FetchCountryBiIdUseCase
import com.techtest.countryexplorer.domain.usecase.FetchCountryListByCodeUseCase
import com.techtest.countryexplorer.domain.usecase.FetchCountryListUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

@Module
@InstallIn(ViewModelComponent::class)
object UseCaseModule {

    @Provides
    @ViewModelScoped
    fun provideFetchCountryBiIdUseCase(
        countryRepository: CountryRepository
    ) = FetchCountryBiIdUseCase(countryRepository)

    @Provides
    @ViewModelScoped
    fun provideFetchCountryListByCodeUseCase(
        countryRepository: CountryRepository
    ) = FetchCountryListByCodeUseCase(countryRepository)

    @Provides
    @ViewModelScoped
    fun provideFetchCountryListUseCase(
        countryRepository: CountryRepository
    ) = FetchCountryListUseCase(countryRepository)
}