package com.techtest.countryexplorer.ui.screens.list

import com.techtest.countryexplorer.domain.model.CountryModel
import java.util.UUID

object CountryDummyData {

    val mockCountries = listOf(
        CountryModel(
            id = UUID.randomUUID().toString(),
            commonName = "Colombia",
            officialName = "República de Colombia",
            capital = "Bogotá",
            region = "Americas",
            subregion = "South America",
            formattedPopulation = "51.2M",
            formattedArea = "1,141,748 km²",
            flagUrl = "https://flags.restcountries.com/v5/w640/af.png",
            latitude = 4.570868,
            longitude = -74.297333,
            languages = listOf("Spanish"),
            currencies = listOf("Colombian peso ($)"),
            timezones = listOf("UTC-05:00"),
            borders = listOf("BRA", "COL", "ECU", "PAN", "PER", "VEN")
        ),
        CountryModel(
            id = UUID.randomUUID().toString(),
            commonName = "Spain",
            officialName = "Kingdom of Spain",
            capital = "Madrid",
            region = "Europe",
            subregion = "Southern Europe",
            formattedPopulation = "47.4M",
            formattedArea = "505,992 km²",
            flagUrl = "https://flags.restcountries.com/v5/w640/af.png",
            latitude = 40.463667,
            longitude = -3.74922,
            languages = listOf("Spanish"),
            currencies = listOf("Euro (€)"),
            timezones = listOf("UTC+01:00"),
            borders = listOf("AND", "FRA", "GIB", "PRT", "MAR")
        )
    )
}