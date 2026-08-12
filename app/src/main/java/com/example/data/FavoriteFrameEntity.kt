package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_frames")
data class FavoriteFrameEntity(
    @PrimaryKey val frameId: String,
    val frameTitle: String,
    val category: String,
    val isPro: Boolean = false,
    val dateAdded: Long = System.currentTimeMillis()
)
