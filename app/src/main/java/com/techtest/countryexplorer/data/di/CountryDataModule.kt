package com.techtest.countryexplorer.data.di

import com.techtest.countryexplorer.core.network.client.ApiServiceFactory
import com.techtest.countryexplorer.data.api.CountryApiService
import dagger.Module
import dagger.Provides
import dagger.Reusable
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class CountryDataModule {
    @Provides
    @Reusable
    fun provideCountryApi(factory: ApiServiceFactory): CountryApiService {
        return factory.create(CountryApiService::class.java)
    }
}
