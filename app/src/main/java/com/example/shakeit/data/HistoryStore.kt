package com.example.shakeit.data

import androidx.compose.runtime.mutableStateOf

// we keep the decisions in a list for now, the database comes in milestone 3
object HistoryStore {

    var items = mutableStateOf(listOf<Decision>())

    fun add(text: String) {
        val decision = Decision(text, System.currentTimeMillis())
        items.value = items.value + decision
    }

    fun clear() {
        items.value = emptyList()
    }
}
