package com.example.funnycombination.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Score::class], version = 1)
abstract class ScoreDatabase : RoomDatabase() {
    abstract fun scoreDao(): ScoreDao

    companion object {
        private var instance: ScoreDatabase? = null
        fun getDb(ctx: Context): ScoreDatabase {
            if (instance == null) {
                instance = Room.databaseBuilder(
                    ctx.applicationContext,
                    ScoreDatabase::class.java, "score_db"
                ).build()
            }
            return instance!!
        }
    }
}
