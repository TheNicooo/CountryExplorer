package com.techtest.countryexplorer.data.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "countries")
data class CountryEntity(
    @PrimaryKey(autoGenerate = false)
    @ColumnInfo(name = "id")
    val id: String,
    @ColumnInfo(name = "common_name")
    val commonName: String,
    @ColumnInfo(name = "official_name")
    val officialName: String,
    @ColumnInfo(name = "capital")
    val capital: String,
    @ColumnInfo(name = "region")
    val region: String,
    @ColumnInfo(name = "subregion")
    val subregion: String,
    @ColumnInfo(name = "formatted_population")
    val formattedPopulation: String,
    @ColumnInfo(name = "formatted_area")
    val formattedArea: String,
    @ColumnInfo(name = "flag_url")
    val flagUrl: String,
    @ColumnInfo(name = "latitude")
    val latitude: Double,
    @ColumnInfo(name = "longitude")
    val longitude: Double,
    @ColumnInfo(name = "languages")
    val languages: String,
    @ColumnInfo(name = "currencies")
    val currencies: String,
    @ColumnInfo(name = "timezones")
    val timezones: String,
    @ColumnInfo(name = "borders")
    val borders: String
)
