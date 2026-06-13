package com.techtest.countryexplorer.data.datasource.di

import com.techtest.countryexplorer.data.datasource.remote.country.CountryRemoteDataSource
import com.techtest.countryexplorer.data.datasource.remote.country.CountryRemoteDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityRetainedComponent

@Module
@InstallIn(ActivityRetainedComponent::class)
abstract class DataSourceModule {

    @Binds
    abstract fun bindCountryRemoteDataSource(
        remoteDataSourceImpl: CountryRemoteDataSourceImpl
    ): CountryRemoteDataSource
}