package com.app.pokedex.di

import android.content.Context
import androidx.room.Room
import com.app.pokedex.data.local.AppDatabase
import com.app.pokedex.data.local.FavoritePokemonDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "pokedex.db").build()

    @Provides
    fun provideFavoritePokemonDao(db: AppDatabase): FavoritePokemonDao =
        db.favoritePokemonDao()
}
