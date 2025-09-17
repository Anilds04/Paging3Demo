package com.example.paging3demo.di

import android.content.Context
import androidx.room.Room
import com.example.paging3demo.data.local.UnsplashedDatabase
import com.example.paging3demo.utils.Constants.UNSPLASH_DATABASE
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
    fun providesDataBase(@ApplicationContext context: Context): UnsplashedDatabase {
        return Room.databaseBuilder(
            context,
            UnsplashedDatabase::class.java,
            UNSPLASH_DATABASE
        ).build()
    }
}