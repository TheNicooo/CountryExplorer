package com.techtest.countryexplorer.data.api

import com.techtest.countryexplorer.data.model.CountryDto
import retrofit2.http.GET
import retrofit2.http.Path

interface CountryApiService {

    @GET("countries")
    suspend fun getAllCountries(): List<CountryDto>

    @GET("name/{name}")
    suspend fun getCountryByName(@Path("name") name: String): List<CountryDto>

    @GET("alpha/{code}")
    suspend fun getCountryByCode(@Path("code") code: String): CountryDto
}
