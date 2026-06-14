package com.techtest.countryexplorer.data.network.api

import com.techtest.countryexplorer.data.network.dto.CountryDto
import com.techtest.countryexplorer.data.network.dto.response.BaseResponseDto
import retrofit2.http.GET
import retrofit2.http.Path

interface CountryApiService {

    @GET("countries/v5?pretty")
    suspend fun getAllCountries(): BaseResponseDto<List<CountryDto>>

    @GET("countries/v5/alpha/{code}")
    suspend fun getCountriesByCode(
        @Path("code") code: String
    ): BaseResponseDto<List<CountryDto>>

    @GET("countries/v5/alpha/{code}")
    suspend fun getCountryById(
        @Path("code") code: String
    ): BaseResponseDto<CountryDto?>
}