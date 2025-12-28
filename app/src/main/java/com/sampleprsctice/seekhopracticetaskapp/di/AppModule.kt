package com.sampleprsctice.seekhopracticetaskapp.di

import android.content.Context
import androidx.room.Room
import com.sampleprsctice.seekhopracticetaskapp.data.local.AnimeDatabase
import com.sampleprsctice.seekhopracticetaskapp.data.local.dao.AnimeDao
import com.sampleprsctice.seekhopracticetaskapp.data.repository.AnimeRepository
import com.sampleprsctice.seekhopracticetaskapp.presentation.common.utils.NetworkHelper
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAnimeDatabase(@ApplicationContext context: Context): AnimeDatabase {
        return Room.databaseBuilder(
            context,
            AnimeDatabase::class.java,
            "anime_database"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideAnimeDao(database: AnimeDatabase) = database.animeDao()

    @Provides
    @Singleton
    fun provideNetworkHelper(@ApplicationContext context: Context) = NetworkHelper(context)

    @Provides
    @Singleton
    fun provideAnimeRepository(
        animeDao: AnimeDao,
        networkHelper: NetworkHelper
    ): AnimeRepository {
        return AnimeRepository(animeDao, networkHelper)
    }
}