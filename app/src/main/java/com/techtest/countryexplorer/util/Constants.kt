package com.techtest.countryexplorer.util

import com.techtest.countryexplorer.BuildConfig

object Constants {
    const val BASE_URL = "https://api.restcountries.com/"
    const val TIMEOUT_SECONDS = 30L
    const val REGION_ALL = "All"
    const val DEFAULT_EMPTY_STRING = ""
    val REGIONS_LIST = listOf(REGION_ALL, "Africa", "Americas", "Asia", "Europe", "Oceania")
    const val ERROR_UNKNOWN = "Unknown error"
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
    const val HEADER_AUTHORIZATION = "Authorization"
    const val HEADER_ACCEPT = "Accept"
    const val MEDIATYPE_JSON = "application/json"
    const val TOKEN_PREFIX = "Bearer "
    const val DATABASE_VERSION = 1
    const val DATABASE_NAME = BuildConfig.DATABASE_NAME
    const val COUNTRY_NOT_FOUND = "Country not found"
}