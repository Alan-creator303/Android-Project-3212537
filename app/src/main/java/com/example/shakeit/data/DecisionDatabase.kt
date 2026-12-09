package com.example.shakeit.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

// the database that keeps every decision, so the history is still there after a restart
class DecisionDatabase(context: Context) :
    SQLiteOpenHelper(context, NAME, null, VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE $TABLE (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "text TEXT NOT NULL, " +
                "time INTEGER NOT NULL)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE")
        onCreate(db)
    }

    // save one decision and give back its new id
    fun insert(text: String, time: Long): Long {
        val values = ContentValues()
        values.put("text", text)
        values.put("time", time)
        return writableDatabase.insert(TABLE, null, values)
    }

    // read all decisions, newest first
    fun all(): List<Decision> {
        val list = mutableListOf<Decision>()
        val cursor = readableDatabase.query(
            TABLE,
            arrayOf("id", "text", "time"),
            null,
            null,
            null,
            null,
            "id DESC"
        )
        while (cursor.moveToNext()) {
            list.add(Decision(cursor.getString(1), cursor.getLong(2), cursor.getLong(0)))
        }
        cursor.close()
        return list
    }

    fun deleteAll() {
        writableDatabase.delete(TABLE, null, null)
    }

    // remove one row, we find it with its id
    fun delete(id: Long) {
        writableDatabase.delete(TABLE, "id = ?", arrayOf(id.toString()))
    }

    companion object {
        private const val NAME = "shakeit.db"
        private const val VERSION = 1
        private const val TABLE = "decisions"
    }
}
