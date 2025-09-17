package com.example.paging3demo.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.paging3demo.data.local.dao.UnsplashedImageDao
import com.example.paging3demo.data.local.dao.UnsplashedRemoteKeysDao
import com.example.paging3demo.model.UnsplashedImage
import com.example.paging3demo.model.UnsplashedRemoteKeys


@Database(entities = [UnsplashedImage::class, UnsplashedRemoteKeys::class], version = 1)
abstract class UnsplashedDatabase : RoomDatabase(){

    abstract fun unsplashImageDao(): UnsplashedImageDao
    abstract fun unsplashRemoteKeysDao(): UnsplashedRemoteKeysDao
}