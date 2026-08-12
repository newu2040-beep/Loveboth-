package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "projects")
data class ProjectEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val thumbnailPath: String = "",
    val frameId: String,
    val frameColorHex: String = "#9E80E8",
    val aspectRatio: String = "3:4",
    val filterName: String = "Original",
    val photosJson: String = "[]",
    val stickersJson: String = "[]",
    val textOverlaysJson: String = "[]",
    val adjustmentsJson: String = "{}",
    val creationTimestamp: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false
)
