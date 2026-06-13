package com.techtest.countryexplorer.data.network.dto

data class CountryDto(
    val uuid: String?,
    val name: NameDto?,
    val capital: List<String>?,
    val region: String?,
    val subregion: String?,
    val population: Long?,
    val area: Double?,
    val flags: FlagsDto?,
    val coordinates: CoordinateDto?,
    val languages: Map<String, String>?,
    val currencies: Map<String, CurrencyDto>?,
    val borders: List<String>?,
    val timezones: List<String>?,
    val cca3: String?
)

data class NameDto(
    val common: String?,
    val official: String?
)

data class FlagsDto(
    val png: String?,
    val svg: String?
)

data class CurrencyDto(
    val name: String?,
    val symbol: String?
)

data class CoordinateDto(
    val lat: Double?,
    val lng: Double?
)