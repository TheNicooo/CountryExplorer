package com.techtest.countryexplorer.data.api

import com.techtest.countryexplorer.data.model.CountryDto
import retrofit2.http.GET
import retrofit2.http.Path

interface CountryApiService {

    @GET("all?fields=name,capital,region,subregion,population,area,flags,latlng,cca3")
    suspend fun getAllCountries(): List<CountryDto>

    @GET("alpha/{code}")
    suspend fun getCountryByCode(@Path("code") code: String): List<CountryDto>
}