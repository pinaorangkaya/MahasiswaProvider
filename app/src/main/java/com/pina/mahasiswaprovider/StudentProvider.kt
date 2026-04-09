package com.pina.mahasiswaprovider

import android.content.*
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.net.Uri

class StudentProvider : ContentProvider() {

    companion object {
        const val AUTHORITY = "com.example.mahasiswaprovider"
        val CONTENT_URI: Uri = Uri.parse("content://$AUTHORITY/mahasiswa")

        private const val MAHASISWA = 1
        private const val MAHASISWA_ID = 2

        private val uriMatcher = UriMatcher(UriMatcher.NO_MATCH).apply {
            addURI(AUTHORITY, "mahasiswa", MAHASISWA)
            addURI(AUTHORITY, "mahasiswa/#", MAHASISWA_ID)
        }
    }

    private lateinit var dbHelper: StudentDbHelper

    override fun onCreate(): Boolean {
        dbHelper = StudentDbHelper(context!!)
        return true
    }

    override fun query(
        uri: Uri,
        projection: Array<out String>?,
        selection: String?,
        selectionArgs: Array<out String>?,
        sortOrder: String?
    ): Cursor? {
        val db = dbHelper.readableDatabase
        val cursor: Cursor
        when (uriMatcher.match(uri)) {
            MAHASISWA -> {
                cursor = db.query(
                    StudentDbHelper.TABLE_NAME,
                    projection,
                    selection,
                    selectionArgs,
                    null,
                    null,
                    sortOrder
                )
            }
            MAHASISWA_ID -> {
                val id = uri.lastPathSegment
                cursor = db.query(
                    StudentDbHelper.TABLE_NAME,
                    projection,
                    "${StudentDbHelper.COLUMN_ID}=?",
                    arrayOf(id),
                    null,
                    null,
                    sortOrder
                )
            }
            else -> throw IllegalArgumentException("Unknown URI: $uri")
        }
        cursor.setNotificationUri(context!!.contentResolver, uri)
        return cursor
    }

    override fun insert(uri: Uri, values: ContentValues?): Uri? {
        val db = dbHelper.writableDatabase
        val id: Long
        when (uriMatcher.match(uri)) {
            MAHASISWA -> {
                id = db.insert(StudentDbHelper.TABLE_NAME, null, values)
            }
            else -> throw IllegalArgumentException("Unknown URI: $uri")
        }

        if (id > 0) {
            context!!.contentResolver.notifyChange(uri, null)
            return ContentUris.withAppendedId(CONTENT_URI, id)
        }
        return null
    }

    override fun update(
        uri: Uri,
        values: ContentValues?,
        selection: String?,
        selectionArgs: Array<out String>?
    ): Int {
        val db = dbHelper.writableDatabase
        val rowsUpdated: Int
        when (uriMatcher.match(uri)) {
            MAHASISWA -> {
                rowsUpdated = db.update(StudentDbHelper.TABLE_NAME, values, selection, selectionArgs)
            }
            MAHASISWA_ID -> {
                val id = uri.lastPathSegment
                rowsUpdated = db.update(
                    StudentDbHelper.TABLE_NAME,
                    values,
                    "${StudentDbHelper.COLUMN_ID}=?",
                    arrayOf(id)
                )
            }
            else -> throw IllegalArgumentException("Unknown URI: $uri")
        }

        if (rowsUpdated != 0) {
            context!!.contentResolver.notifyChange(uri, null)
        }
        return rowsUpdated
    }

    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<out String>?): Int {
        val db = dbHelper.writableDatabase
        val rowsDeleted: Int
        when (uriMatcher.match(uri)) {
            MAHASISWA -> {
                rowsDeleted = db.delete(StudentDbHelper.TABLE_NAME, selection, selectionArgs)
            }
            MAHASISWA_ID -> {
                val id = uri.lastPathSegment
                rowsDeleted = db.delete(
                    StudentDbHelper.TABLE_NAME,
                    "${StudentDbHelper.COLUMN_ID}=?",
                    arrayOf(id)
                )
            }
            else -> throw IllegalArgumentException("Unknown URI: $uri")
        }

        if (rowsDeleted != 0) {
            context!!.contentResolver.notifyChange(uri, null)
        }
        return rowsDeleted
    }

    override fun getType(uri: Uri): String? {
        return when (uriMatcher.match(uri)) {
            MAHASISWA -> "vnd.android.cursor.dir/$AUTHORITY.mahasiswa"
            MAHASISWA_ID -> "vnd.android.cursor.item/$AUTHORITY.mahasiswa"
            else -> throw IllegalArgumentException("Unknown URI: $uri")
        }
    }
}
