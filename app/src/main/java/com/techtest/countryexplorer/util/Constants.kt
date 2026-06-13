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

    const val TEXT_UNKNOWN = "Unknown"
    const val TEXT_NOT_AVAILABLE = "N/A"
    const val ZERO_FLOAT = 0.0
    const val ZERO_INDEX = 0
    const val ONE_INDEX = 1
    const val TEXT_ZERO_KM2 = "0 km²"
    const val FORMAT_KM2 = "%s km²"
    const val FORMAT_BILLIONS = "%.1fB"
    const val FORMAT_MILLIONS = "%.1fM"
    const val FORMAT_THOUSANDS = "%.1fK"
    const val LIMIT_BILLION = 1_000_000_000L
    const val LIMIT_MILLION = 1_000_000L
    const val LIMIT_THOUSAND = 1_000L
    const val LIST_SEPARATOR = ", "
}