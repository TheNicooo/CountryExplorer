package com.techtest.countryexplorer.domain.mapper

import android.util.Log
import com.techtest.countryexplorer.data.database.entity.CountryEntity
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
import java.text.SimpleDateFormat
import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

fun CountryDto.toDomain(): CountryModel {
    val numberFormat = NumberFormat.getInstance(Locale.getDefault())

    return CountryModel(
        id = uuid.orEmpty(),
        commonName = names?.common ?: TEXT_UNKNOWN,
        officialName = names?.official ?: TEXT_UNKNOWN,
        capital = capitals?.joinToString(LIST_SEPARATOR) { it.name.orEmpty() } ?: TEXT_NOT_AVAILABLE,
        region = region ?: TEXT_NOT_AVAILABLE,
        subregion = subregion ?: TEXT_NOT_AVAILABLE,
        formattedPopulation = formatPopulation(population),
        formattedArea = area?.kilometers?.let { areaValue ->
            String.format(Locale.US, FORMAT_KM2, numberFormat.format(areaValue))
        } ?: TEXT_ZERO_KM2,
        flagUrl = flag?.png ?: flag?.svg.orEmpty(),
        latitude = coordinates?.lat ?: ZERO_FLOAT,
        longitude = coordinates?.lng ?: ZERO_FLOAT,
        languages = languages?.map { it.name.orEmpty() }.orEmpty(),
        currencies = currencies?.map { "${it.code}, ${it.name} (${it.symbol})" }.orEmpty(),
        timezones = timezones?.map { formatTimezoneToLocalTime(it) }.orEmpty(),
        borders = borders.orEmpty()
    )
}

fun CountryDto.toEntity(): CountryEntity {
    val numberFormat = NumberFormat.getInstance(Locale.getDefault())
    val languagesString = languages?.joinToString(LIST_SEPARATOR) { it.name.orEmpty() }.orEmpty()
    val currenciesString = currencies?.joinToString(LIST_SEPARATOR) { "${it.code}, ${it.name} (${it.symbol})" }.orEmpty()
    val timezonesString = timezones?.joinToString(LIST_SEPARATOR) { formatTimezoneToLocalTime(it) }.orEmpty()
    val bordersString = borders?.joinToString(LIST_SEPARATOR).orEmpty()

    return CountryEntity(
        id = uuid.orEmpty(),
        commonName = names?.common ?: TEXT_UNKNOWN,
        officialName = names?.official ?: TEXT_UNKNOWN,
        capital = capitals?.joinToString(LIST_SEPARATOR) { it.name.orEmpty() }
            ?: TEXT_NOT_AVAILABLE,
        region = region ?: TEXT_NOT_AVAILABLE,
        subregion = subregion ?: TEXT_NOT_AVAILABLE,
        formattedPopulation = formatPopulation(population),
        formattedArea = area?.kilometers?.let { areaValue ->
            String.format(Locale.US, FORMAT_KM2, numberFormat.format(areaValue))
        } ?: TEXT_ZERO_KM2,
        flagUrl = flag?.png ?: flag?.svg.orEmpty(),
        latitude = coordinates?.lat ?: ZERO_FLOAT,
        longitude = coordinates?.lng ?: ZERO_FLOAT,
        languages = languagesString,
        currencies = currenciesString,
        timezones = timezonesString,
        borders = bordersString
    )
}

fun CountryEntity.toDomain(): CountryModel = CountryModel(
    id = id,
    commonName = commonName,
    officialName = officialName,
    capital = capital,
    region = region,
    subregion = subregion,
    formattedPopulation = formattedPopulation,
    formattedArea = formattedArea,
    flagUrl = flagUrl,
    latitude = latitude,
    longitude = longitude,
    languages = if (languages.isEmpty()) emptyList() else languages.split(LIST_SEPARATOR),
    currencies = if (currencies.isEmpty()) emptyList() else currencies.split(LIST_SEPARATOR),
    timezones = if (timezones.isEmpty()) emptyList() else timezones.split(LIST_SEPARATOR),
    borders = if (borders.isEmpty()) emptyList() else borders.split(LIST_SEPARATOR)
)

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

private fun formatTimezoneToLocalTime(timezoneStr: String): String {
    return try {
        val offsetId = timezoneStr.replace("UTC", "GMT").ifEmpty { "GMT" }
        val timeZone = TimeZone.getTimeZone(offsetId)
        val calendar = Calendar.getInstance(timeZone)
        val formatter = SimpleDateFormat("hh:mm a", Locale.getDefault()).apply {
            this.timeZone = timeZone
        }
        val formattedTime = formatter.format(calendar.time)
        val displayOffset = timezoneStr.replace("UTC", "").ifEmpty { "+00:00" }
        "$formattedTime (GMT$displayOffset)"
    } catch (exception: Exception) {
        Log.e("CountryMapper", "Error al formatear zona horaria: ${exception.message.orEmpty()}")
        timezoneStr
    }
}