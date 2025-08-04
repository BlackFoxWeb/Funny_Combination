package com.example.funnycombination.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ScoreDao {
    @Insert
    suspend fun add(s: Score)

    @Query("SELECT * FROM Score ORDER BY combo DESC")
    suspend fun getAll(): List<Score>
}
