package com.techtest.countryexplorer.data.network.di

import com.techtest.countryexplorer.BuildConfig
import com.techtest.countryexplorer.data.network.api.CountryApiService
import com.techtest.countryexplorer.data.network.interceptor.AuthInterceptor
import com.techtest.countryexplorer.util.Constants
import com.techtest.countryexplorer.util.Constants.TIMEOUT_SECONDS
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

@Module
@InstallIn(SingletonComponent::class)
object ApiModule {

    @Provides
    fun provideOkHttpClientApi(
        authInterceptor: AuthInterceptor
    ): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        return OkHttpClient.Builder()
            .callTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .readTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .connectTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .retryOnConnectionFailure(true)
            .addInterceptor(authInterceptor)
            .apply { if(BuildConfig.DEBUG) addInterceptor(logging) }
            .build()
    }

    @Provides
    fun provideRetrofitApi(
        okHttpClient: OkHttpClient
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    fun provideApiApi(
        retrofit: Retrofit
    ): CountryApiService {
        return retrofit.create(
            CountryApiService::class.java
        )
    }
}