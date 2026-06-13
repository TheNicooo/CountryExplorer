package com.techtest.countryexplorer.domain.model

data class CountryModel(
    val id: String,
    val commonName: String,
    val officialName: String,
    val capital: String,
    val region: String,
    val subregion: String,
    val formattedPopulation: String,
    val formattedArea: String,
    val flagUrl: String,
    val latitude: Double,
    val longitude: Double,
    val languages: List<String>,
    val currencies: List<String>,
    val timezones: List<String>,
    val borders: List<String>
)
