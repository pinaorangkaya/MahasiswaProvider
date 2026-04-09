package com.pina.mahasiswaprovider

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class StudentDbHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME = "student.db"
        const val DATABASE_VERSION = 1
        const val TABLE_NAME = "mahasiswa"
        const val COLUMN_ID = "_id"
        const val COLUMN_NAMA = "nama"
        const val COLUMN_NIM = "nim"
        const val COLUMN_PRODI = "prodi"
        const val COLUMN_SEMESTER = "semester"
        const val COLUMN_IPK = "ipk"

        private const val SQL_CREATE_ENTRIES =
            "CREATE TABLE $TABLE_NAME (" +
                    "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "$COLUMN_NAMA TEXT," +
                    "$COLUMN_NIM TEXT," +
                    "$COLUMN_PRODI TEXT," +
                    "$COLUMN_SEMESTER INTEGER," +
                    "$COLUMN_IPK REAL)"

        private const val SQL_DELETE_ENTRIES = "DROP TABLE IF EXISTS $TABLE_NAME"
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(SQL_CREATE_ENTRIES)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL(SQL_DELETE_ENTRIES)
        onCreate(db)
    }
}
