package com.techtest.countryexplorer.data.model

import com.google.gson.annotations.SerializedName

data class CountryDto(
    @SerializedName("name") val name: String?,
    @SerializedName("capital") val capital: String?,
    @SerializedName("region") val region: String?,
    @SerializedName("subregion") val subregion: String?,
    @SerializedName("population") val population: Long?,
    @SerializedName("area") val area: Double?,
    @SerializedName("flags") val flags: FlagsDto?,
    @SerializedName("latlng") val latlng: List<Double>?,
    @SerializedName("languages") val languages: List<LanguageDto>?,
    @SerializedName("currencies") val currencies: List<CurrencyDto>?,
    @SerializedName("alpha3Code") val alpha3Code: String?,
    @SerializedName("nativeName") val nativeName: String?
)

data class FlagsDto(
    @SerializedName("png") val png: String?,
    @SerializedName("svg") val svg: String?
)

data class LanguageDto(
    @SerializedName("iso639_1") val iso639_1: String?,
    @SerializedName("iso639_2") val iso639_2: String?,
    @SerializedName("name") val name: String?,
    @SerializedName("nativeName") val nativeName: String?
)

data class CurrencyDto(
    @SerializedName("code") val code: String?,
    @SerializedName("name") val name: String?,
    @SerializedName("symbol") val symbol: String?
)
