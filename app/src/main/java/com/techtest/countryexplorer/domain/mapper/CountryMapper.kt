package com.techtest.countryexplorer.domain.mapper

import com.techtest.countryexplorer.data.network.dto.CountryDto
import com.techtest.countryexplorer.domain.model.CountryModel
import java.text.NumberFormat
import java.util.Locale

fun CountryDto.toDomain(): CountryModel {
    val numberFormat = NumberFormat.getInstance(Locale.getDefault())
    
    return CountryModel(
        commonName = name?.common ?: "Unknown",
        officialName = name?.official ?: "Unknown",
        capital = capital?.joinToString(", ") ?: "N/A",
        region = region ?: "N/A",
        subregion = subregion ?: "N/A",
        formattedPopulation = population?.let { numberFormat.format(it) } ?: "0",
        formattedArea = area?.let { "${numberFormat.format(it)} km²" } ?: "0 km²",
        flagUrl = flags?.png ?: flags?.svg ?: "",
        latitude = latlng?.getOrNull(0) ?: 0.0,
        longitude = latlng?.getOrNull(1) ?: 0.0,
        languages = languages?.values?.toList() ?: emptyList(),
        currencies = currencies?.values?.map { "${it.name} (${it.symbol})" } ?: emptyList(),
        timezones = timezones ?: emptyList(),
        borders = borders ?: emptyList()
    )
}
