package com.pina.mahasiswaprovider

import android.content.ContentValues
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<Button>(R.id.btnInsertDummy).setOnClickListener {
            insertDummyData()
        }
    }

    private fun insertDummyData() {
        val values = arrayOf(
            ContentValues().apply {
                put(StudentDbHelper.COLUMN_NAMA, "Andi Wijaya")
                put(StudentDbHelper.COLUMN_NIM, "22010101")
                put(StudentDbHelper.COLUMN_PRODI, "Teknik Informatika")
                put(StudentDbHelper.COLUMN_SEMESTER, 4)
                put(StudentDbHelper.COLUMN_IPK, 3.75)
            },
            ContentValues().apply {
                put(StudentDbHelper.COLUMN_NAMA, "Budi Santoso")
                put(StudentDbHelper.COLUMN_NIM, "22010102")
                put(StudentDbHelper.COLUMN_PRODI, "Sistem Informasi")
                put(StudentDbHelper.COLUMN_SEMESTER, 2)
                put(StudentDbHelper.COLUMN_IPK, 3.45)
            },
            ContentValues().apply {
                put(StudentDbHelper.COLUMN_NAMA, "Citra Lestari")
                put(StudentDbHelper.COLUMN_NIM, "22010103")
                put(StudentDbHelper.COLUMN_PRODI, "Teknik Komputer")
                put(StudentDbHelper.COLUMN_SEMESTER, 6)
                put(StudentDbHelper.COLUMN_IPK, 3.90)
            }
        )

        var count = 0
        for (value in values) {
            val uri = contentResolver.insert(StudentProvider.CONTENT_URI, value)
            if (uri != null) count++
        }

        Toast.makeText(this, "$count Data Berhasil Ditambahkan", Toast.LENGTH_SHORT).show()
    }
}
