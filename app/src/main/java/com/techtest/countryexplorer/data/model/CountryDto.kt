package com.techtest.countryexplorer.data.model

data class CountryDto(
    val name: String?,
    val capital: String?,
    val region: String?,
    val subregion: String?,
    val population: Long?,
    val area: Double?,
    val flags: FlagsDto?,
    val latlng: List<Double>?,
    val languages: List<LanguageDto>?,
    val currencies: List<CurrencyDto>?,
    val alpha3Code: String?,
    val nativeName: String?
)

data class FlagsDto(
    val png: String?,
    val svg: String?
)

data class LanguageDto(
    val iso639_1: String?,
    val iso639_2: String?,
    val name: String?,
    val nativeName: String?
)

data class CurrencyDto(
    val code: String?,
    val name: String?,
    val symbol: String?
)