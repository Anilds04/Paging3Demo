package com.example.paging3demo.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.paging3demo.utils.Constants

@Entity(tableName = Constants.UNSPLASHED_REMOTE_KEYS)
data class UnsplashedRemoteKeys (
    @PrimaryKey(autoGenerate = false)
    val id : Int,
    val nextPage : Int?,
    val previousPage : Int?
)