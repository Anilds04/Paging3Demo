package com.example.paging3demo.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.paging3demo.model.UnsplashedRemoteKeys


@Dao
interface UnsplashedRemoteKeysDao {

    @Query("SELECT * FROM unsplash_remote_keys WHERE id = :id")
    suspend fun getRemoteKeys(id: Int): UnsplashedRemoteKeys

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addAllRemoteKeys(remoteKeys: List<UnsplashedRemoteKeys>)

    @Query("DELETE FROM unsplash_remote_keys")
    suspend fun deleteAllRemoteKeys()
}