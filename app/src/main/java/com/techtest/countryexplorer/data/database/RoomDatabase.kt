package com.techtest.countryexplorer.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.techtest.countryexplorer.data.database.dao.CountryDao
import com.techtest.countryexplorer.data.database.entity.CountryEntity
import com.techtest.countryexplorer.util.Constants.DATABASE_VERSION

@Database(
    entities = [CountryEntity::class],
    version = DATABASE_VERSION
)
abstract class RoomDatabase: RoomDatabase() {

    abstract fun getCountryDao(): CountryDao
}