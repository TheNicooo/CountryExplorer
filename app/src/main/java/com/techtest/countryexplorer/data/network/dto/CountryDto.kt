package com.techtest.countryexplorer.data.network.dto

import com.google.gson.annotations.SerializedName

data class CountryDto(
    val uuid: String?,
    val names: NameDto?,
    val capitals: List<CapitalDto>?,
    val region: String?,
    val subregion: String?,
    val population: Long?,
    val area: AreaDto?,
    val flag: FlagsDto?,
    val coordinates: CoordinateDto?,
    val languages: List<LanguageDto>?,
    val currencies: List<CurrencyDto>?,
    val borders: List<String>?,
    val timezones: List<String>?,
    private val codes: CodesDto?
) {
    val cca3: String?
        get() = codes?.alpha3
}

data class NameDto(
    val common: String?,
    val official: String?
)

data class CapitalDto(
    val name: String?
)

data class FlagsDto(
    @SerializedName("url_png")
    val png: String?,
    @SerializedName("url_svg")
    val svg: String?
)

data class CoordinateDto(
    val lat: Double?,
    val lng: Double?
)

data class CurrencyDto(
    val code: String?,
    val name: String?,
    val symbol: String?
)

data class AreaDto(
    val kilometers: Double?,
    val miles: Double?
)

data class LanguageDto(
    val name: String?
)

data class CodesDto(
    @SerializedName("alpha_3")
    val alpha3: String?
)