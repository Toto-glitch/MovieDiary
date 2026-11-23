package com.example.moviediary.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.moviediary.models.Genre
import kotlinx.coroutines.flow.Flow

@Dao
interface GenreDao {

    @Insert
    suspend fun insert(genre: Genre): Long

    @Query("SELECT * FROM genres")
    fun getAllGenres(): Flow<List<Genre>>

    @Query("SELECT * FROM genres")
    suspend fun getAllGenresOnce(): List<Genre>

    @Query("SELECT * FROM genres WHERE id = :id")
    suspend fun getGenreById(id: Long): Genre?

    @Query("SELECT * FROM genres WHERE name = :name COLLATE NOCASE LIMIT 1")
    suspend fun findByName(name: String): Genre?
}