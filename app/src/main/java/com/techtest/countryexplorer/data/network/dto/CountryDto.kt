package com.techtest.countryexplorer.data.network.dto

import com.google.gson.annotations.SerializedName

data class CountryDto(
    val uuid: String?,
    @SerializedName("names")
    val name: NameDto?,
    @SerializedName("capitals")
    val capital: List<CapitalDto>?,
    val region: String?,
    val subregion: String?,
    val population: Long?,
    @SerializedName("area")
    val area: AreaDto?,
    @SerializedName("flag")
    val flags: FlagsDto?,
    val coordinates: CoordinateDto?,
    val languages: List<LanguageDto>?,
    val currencies: List<CurrencyDto>?,
    val borders: List<String>?,
    val timezones: List<String>?,
    @SerializedName("codes")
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
    @SerializedName("latitude")
    val lat: Double?,
    @SerializedName("longitude")
    val lng: Double?
)

data class CurrencyDto(
    val name: String?,
    val symbol: String?
)

data class AreaDto(
    @SerializedName("square_kilometers")
    val squareKilometers: Double?
) {
    val value: Double?
        get() = squareKilometers
}

data class LanguageDto(
    val name: String?
)

data class CodesDto(
    @SerializedName("alpha_3")
    val alpha3: String?
)