package com.example.shakeit.data

import android.content.Context
import androidx.compose.runtime.mutableStateOf

// the history is kept in the database and mirrored in a state list for the screens
object HistoryStore {

    private var database: DecisionDatabase? = null

    var items = mutableStateOf(listOf<Decision>())

    // called once when the app starts
    fun start(context: Context) {
        database = DecisionDatabase(context.applicationContext)
        load()
    }

    fun add(text: String) {
        val time = System.currentTimeMillis()
        // insert returns the new id, so we can put the row in the list without
        // reading the whole table again
        val id = database?.insert(text, time) ?: 0
        items.value = listOf(Decision(text, time, id)) + items.value
    }

    fun clear() {
        database?.deleteAll()
        load()
    }

    // remove just one decision from the history
    fun delete(id: Long) {
        database?.delete(id)
        load()
    }

    // read the whole table again, newest first
    private fun load() {
        items.value = database?.all() ?: emptyList()
    }
}
