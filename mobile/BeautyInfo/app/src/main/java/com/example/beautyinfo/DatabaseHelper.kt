package com.example.beautyinfo

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "BeautyInfo.db"
        private const val DATABASE_VERSION = 1

        private const val TABLE_NAME = "makeup"
        private const val COL_ID = "id"
        private const val COL_NAMA = "nama_produk"
        private const val COL_BRAND = "brand"
        private const val COL_KATEGORI = "kategori"
        private const val COL_HARGA = "harga"
        private const val COL_SHADE = "shade"
        private const val COL_FINISH = "finish"
        private const val COL_DESKRIPSI = "deskripsi"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_NAME (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NAMA TEXT NOT NULL,
                $COL_BRAND TEXT NOT NULL,
                $COL_KATEGORI TEXT NOT NULL,
                $COL_HARGA INTEGER,
                $COL_SHADE TEXT,
                $COL_FINISH TEXT,
                $COL_DESKRIPSI TEXT
            )
        """.trimIndent()

        db.execSQL(createTable)
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun tambahMakeup(makeup: Makeup): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_NAMA, makeup.namaProduk)
            put(COL_BRAND, makeup.brand)
            put(COL_KATEGORI, makeup.kategori)
            put(COL_HARGA, makeup.harga)
            put(COL_SHADE, makeup.shade)
            put(COL_FINISH, makeup.finish)
            put(COL_DESKRIPSI, makeup.deskripsi)
        }

        val result = db.insert(TABLE_NAME, null, values)
        db.close()
        return result != -1L
    }

    fun semuaMakeup(): ArrayList<Makeup> {
        val daftar = ArrayList<Makeup>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_NAME", null)

        if (cursor.moveToFirst()) {
            do {
                daftar.add(
                    Makeup(
                        id = cursor.getInt(0),
                        namaProduk = cursor.getString(1),
                        brand = cursor.getString(2),
                        kategori = cursor.getString(3),
                        harga = cursor.getInt(4),
                        shade = cursor.getString(5),
                        finish = cursor.getString(6),
                        deskripsi = cursor.getString(7)
                    )
                )
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return daftar
    }

    fun ubahMakeup(makeup: Makeup): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_NAMA, makeup.namaProduk)
            put(COL_BRAND, makeup.brand)
            put(COL_KATEGORI, makeup.kategori)
            put(COL_HARGA, makeup.harga)
            put(COL_SHADE, makeup.shade)
            put(COL_FINISH, makeup.finish)
            put(COL_DESKRIPSI, makeup.deskripsi)
        }

        val result = db.update(
            TABLE_NAME,
            values,
            "$COL_ID = ?",
            arrayOf(makeup.id.toString())
        )

        db.close()
        return result > 0
    }

    fun hapusMakeup(id: Int): Boolean {
        val db = writableDatabase
        val result = db.delete(
            TABLE_NAME,
            "$COL_ID = ?",
            arrayOf(id.toString())
        )

        db.close()
        return result > 0
    }
}
