package com.techtest.countryexplorer.util

object Constants {
    const val BASE_URL = "https://restcountries.com/v3.1/"
    const val TIMEOUT_SECONDS = 30L
    const val MAP_API_KEY = "AIzaSyD4x5m3Kj2qR8nT1vB7wY9pL0oMkHfGjXe"

    const val REGION_ALL = "All"
    const val DEFAULT_EMPTY_STRING = ""
    val REGIONS_LIST = listOf(REGION_ALL, "Africa", "Americas", "Asia", "Europe", "Oceania")

    const val KEY_COUNTRY_ID = "countryId"
    const val ERROR_UNKNOWN = "Unknown error"
    const val ERROR_MISSING_ID = "Country ID is missing"
}