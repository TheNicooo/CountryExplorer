package com.techtest.countryexplorer.domain.mapper

import com.techtest.countryexplorer.data.network.dto.CountryDto
import com.techtest.countryexplorer.domain.mapper.MapperConstants.FORMAT_BILLIONS
import com.techtest.countryexplorer.domain.mapper.MapperConstants.FORMAT_KM2
import com.techtest.countryexplorer.domain.mapper.MapperConstants.FORMAT_MILLIONS
import com.techtest.countryexplorer.domain.mapper.MapperConstants.FORMAT_THOUSANDS
import com.techtest.countryexplorer.domain.mapper.MapperConstants.LIMIT_BILLION
import com.techtest.countryexplorer.domain.mapper.MapperConstants.LIMIT_MILLION
import com.techtest.countryexplorer.domain.mapper.MapperConstants.LIMIT_THOUSAND
import com.techtest.countryexplorer.domain.mapper.MapperConstants.ONE_INDEX
import com.techtest.countryexplorer.domain.mapper.MapperConstants.TEXT_NOT_AVAILABLE
import com.techtest.countryexplorer.domain.mapper.MapperConstants.ZERO_FLOAT
import com.techtest.countryexplorer.domain.mapper.MapperConstants.ZERO_INDEX
import com.techtest.countryexplorer.domain.model.CountryModel
import java.text.NumberFormat
import java.util.Locale

private object MapperConstants {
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
}

fun CountryDto.toDomain(): CountryModel {
    val numberFormat = NumberFormat.getInstance(Locale.getDefault())

    return CountryModel(
        commonName = name?.common ?: MapperConstants.TEXT_UNKNOWN,
        officialName = name?.official ?: MapperConstants.TEXT_UNKNOWN,
        capital = capital?.joinToString(MapperConstants.LIST_SEPARATOR) ?: TEXT_NOT_AVAILABLE,
        region = region ?: TEXT_NOT_AVAILABLE,
        subregion = subregion ?: TEXT_NOT_AVAILABLE,
        formattedPopulation = formatPopulation(population),
        formattedArea = area?.let { String.format(Locale.US, FORMAT_KM2, numberFormat.format(it)) } ?: MapperConstants.TEXT_ZERO_KM2,
        flagUrl = flags?.png ?: flags?.svg.orEmpty(),
        latitude = latlng?.getOrNull(ZERO_INDEX) ?: ZERO_FLOAT,
        longitude = latlng?.getOrNull(ONE_INDEX) ?: ZERO_FLOAT,
        languages = languages?.values?.toList() ?: emptyList(),
        currencies = currencies?.values?.map { "${it.name} (${it.symbol})" } ?: emptyList(),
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