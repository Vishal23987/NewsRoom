package com.example.newsroom.Database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PostDao {

    // Insert a new post, replacing it if it already exists
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPostDao(post: postEntity)

    // Query to get all saved posts, returning as a Flow for real-time updates
    @Query("SELECT * FROM `saved card`")
    fun getAllSavePosts(): Flow<List<postEntity>>
}