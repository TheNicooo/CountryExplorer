package com.techtest.countryexplorer.core.network.di

import com.techtest.countryexplorer.core.network.config.NetworkConfig
import com.techtest.countryexplorer.core.network.config.OkhttpClientFactory
import com.techtest.countryexplorer.core.network.config.RetrofitFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {
    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        return OkhttpClientFactory.create(listOf(loggingInterceptor))
    }

    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit {
        return RetrofitFactory.create(
            baseUrl = NetworkConfig.BASE_URL,
            client = client
        )
    }
}
