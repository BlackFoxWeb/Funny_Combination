package com.example.funnycombination.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.funnycombination.data.Score
import com.example.funnycombination.data.ScoreDatabase
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue


class GameViewModel(app: Application) : AndroidViewModel(app) {

    private val db = ScoreDatabase.getDb(app).scoreDao()
    private val emojis = listOf("\uD83D\uDE0E", "\uD83D\uDE05", "\uD83D\uDE01", "\uD83E\uDD7A", "\uD83E\uDD2F")

    var gameSeq = mutableListOf<String>()
    var userSeq = mutableListOf<String>()
    var lvl by mutableStateOf(1)
    var resultAdded = false
    var showSequence = mutableStateOf(true)

    fun start() {
        lvl = 1
        resultAdded = false
        gameSeq.clear()
        userSeq.clear()
        gameSeq.add(emojis.random())
        showSequence.value = true
    }

    fun nextRound() {
        gameSeq.add(emojis.random())
        userSeq.clear()
        lvl++
        showSequence.value = true
    }

    fun click(emoji: String): Boolean {
        userSeq.add(emoji)
        val idx = userSeq.lastIndex
        if (userSeq[idx] != gameSeq[idx]) return false
        return if (userSeq.size == gameSeq.size) {
            nextRound()
            true
        } else true
    }

    fun saveScore() {
        if (resultAdded) return
        resultAdded = true
        viewModelScope.launch {
            val now = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
            db.add(Score(0, now, lvl - 1))
        }
    }

    suspend fun getAll() = db.getAll()
}
