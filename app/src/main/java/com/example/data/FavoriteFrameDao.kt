package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteFrameDao {
    @Query("SELECT * FROM favorite_frames ORDER BY dateAdded DESC")
    fun getAllFavoriteFrames(): Flow<List<FavoriteFrameEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_frames WHERE frameId = :frameId)")
    fun isFavorite(frameId: String): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(favorite: FavoriteFrameEntity)

    @Query("DELETE FROM favorite_frames WHERE frameId = :frameId")
    suspend fun removeFavorite(frameId: String)
}
