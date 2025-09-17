package com.example.paging3demo.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.paging3demo.utils.Constants

@Entity(tableName = Constants.UNSPLASHED_REMOTE_KEYS)
data class UnsplashedRemoteKeys (
    @PrimaryKey(autoGenerate = false)
    val id : String,
    val nextPage : Int?,
    val prevPage : Int?
)