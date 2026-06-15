package com.techtest.countryexplorer.data.database.di

import android.content.Context
import androidx.room.Room
import com.techtest.countryexplorer.data.database.RoomDatabase
import com.techtest.countryexplorer.util.Constants.DATABASE_NAME
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RoomModule {

    @Singleton
    @Provides
    fun provideRoomDatabase(
        @ApplicationContext context: Context
    ) = Room.databaseBuilder(
        context,
        klass = RoomDatabase::class.java,
        name = DATABASE_NAME
    ).build()

    @Singleton
    @Provides
    fun provideUserDao(
        database: RoomDatabase
    ) = database.getCountryDao()
}