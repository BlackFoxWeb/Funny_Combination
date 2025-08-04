package com.example.funnycombination.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Score(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val date: String,
    val combo: Int
)
