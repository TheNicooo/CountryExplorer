package com.techtest.countryexplorer.data.network.api

import com.techtest.countryexplorer.data.network.dto.CountryDto
import com.techtest.countryexplorer.data.network.dto.response.BaseResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface CountryApiService {

    @GET("countries/v5?pretty")
    suspend fun getAllCountries(): BaseResponseDto<List<CountryDto>>

    @GET("countries/v5")
    suspend fun getCountryById(
        @Query("uuid") uuid: String
    ): BaseResponseDto<List<CountryDto>>
}