package com.example.paging3demo.model

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.paging3demo.utils.Constants
import kotlinx.serialization.Serializable


@Serializable
@Entity(tableName = Constants.UNSPLASHED_IMAGE_TABLE)
data class UnsplashedImage(
    @PrimaryKey(autoGenerate = false)
    val id: String,
    val likes: Int,
    @Embedded
    val urls: Urls,
    @Embedded
    val user: User,
)
