package com.techtest.countryexplorer.domain.mapper

import com.techtest.countryexplorer.domain.model.CountryModel
import com.techtest.countryexplorer.data.network.dto.CountryDto
import com.techtest.countryexplorer.util.Constants.FORMAT_BILLIONS
import com.techtest.countryexplorer.util.Constants.FORMAT_KM2
import com.techtest.countryexplorer.util.Constants.FORMAT_MILLIONS
import com.techtest.countryexplorer.util.Constants.FORMAT_THOUSANDS
import com.techtest.countryexplorer.util.Constants.LIMIT_BILLION
import com.techtest.countryexplorer.util.Constants.LIMIT_MILLION
import com.techtest.countryexplorer.util.Constants.LIMIT_THOUSAND
import com.techtest.countryexplorer.util.Constants.TEXT_NOT_AVAILABLE
import com.techtest.countryexplorer.util.Constants.ZERO_FLOAT
import com.techtest.countryexplorer.util.Constants.LIST_SEPARATOR
import com.techtest.countryexplorer.util.Constants.TEXT_UNKNOWN
import com.techtest.countryexplorer.util.Constants.TEXT_ZERO_KM2
import java.text.NumberFormat
import java.util.Locale

fun CountryDto.toDomain(): CountryModel {
    val numberFormat = NumberFormat.getInstance(Locale.getDefault())

    return CountryModel(
        id = uuid.orEmpty(),
        commonName = name?.common ?: TEXT_UNKNOWN,
        officialName = name?.official ?: TEXT_UNKNOWN,
        capital = capital?.joinToString(LIST_SEPARATOR) { it.name.orEmpty() } ?: TEXT_NOT_AVAILABLE,
        region = region ?: TEXT_NOT_AVAILABLE,
        subregion = subregion ?: TEXT_NOT_AVAILABLE,
        formattedPopulation = formatPopulation(population),
        formattedArea = area?.value?.let { areaValue ->
            String.format(Locale.US, FORMAT_KM2, numberFormat.format(areaValue))
        } ?: TEXT_ZERO_KM2,
        flagUrl = flags?.png ?: flags?.svg.orEmpty(),
        latitude = coordinates?.lat ?: ZERO_FLOAT,
        longitude = coordinates?.lng ?: ZERO_FLOAT,
        languages = languages?.map { it.name.orEmpty() }.orEmpty(),
        currencies = currencies?.map { "${it.name} (${it.symbol})" } ?: emptyList(),
        timezones = timezones ?: emptyList(),
        borders = borders ?: emptyList()
    )
}

private fun formatPopulation(population: Long?): String {
    if (population == null) return TEXT_NOT_AVAILABLE
    return when {
        population >= LIMIT_BILLION -> String.format(
            Locale.US, FORMAT_BILLIONS, population / LIMIT_BILLION.toDouble()
        )
        population >= LIMIT_MILLION -> String.format(
            Locale.US, FORMAT_MILLIONS, population / LIMIT_MILLION.toDouble()
        )
        population >= LIMIT_THOUSAND -> String.format(
            Locale.US, FORMAT_THOUSANDS, population / LIMIT_THOUSAND.toDouble()
        ) else -> population.toString()
    }
}