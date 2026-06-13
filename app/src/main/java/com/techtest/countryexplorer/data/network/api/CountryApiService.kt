package com.techtest.countryexplorer.data.network.api

import com.techtest.countryexplorer.data.network.dto.CountryDto
import retrofit2.http.GET
import retrofit2.http.Path

interface CountryApiService {

    @GET("all?fields=name,capital,region,subregion,population,area,flags,latlng,cca3")
    suspend fun getAllCountries(): List<CountryDto>

    @GET("alpha/{code}")
    suspend fun getCountriesByCode(
        @Path("code") code: String
    ): List<CountryDto>

    @GET("alpha/{code}")
    suspend fun getCountryById(
        @Path("code") code: String
    ): CountryDto?
}