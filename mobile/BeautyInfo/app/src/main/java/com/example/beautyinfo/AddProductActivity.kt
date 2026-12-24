package com.example.beautyinfo

import android.app.Activity
import android.os.Bundle
import android.widget.*
import android.content.Intent

class AddProductActivity : Activity() {

    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_product)

        dbHelper = DatabaseHelper(this)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etBrand = findViewById<EditText>(R.id.etBrand)
        val etKategori = findViewById<EditText>(R.id.etKategori)
        val etHarga = findViewById<EditText>(R.id.etHarga)
        val etShade = findViewById<EditText>(R.id.etShade)
        val etFinish = findViewById<EditText>(R.id.etFinish)
        val etDeskripsi = findViewById<EditText>(R.id.etDeskripsi)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {

            if (etNama.text.isEmpty() ||
                etBrand.text.isEmpty() ||
                etKategori.text.isEmpty() ||
                etHarga.text.isEmpty()) {

                Toast.makeText(
                    this,
                    "Lengkapi data produk terlebih dahulu!",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val makeup = Makeup(
                    namaProduk = etNama.text.toString(),
                    brand = etBrand.text.toString(),
                    kategori = etKategori.text.toString(),
                    harga = etHarga.text.toString().toInt(),
                    shade = etShade.text.toString(),
                    finish = etFinish.text.toString(),
                    deskripsi = etDeskripsi.text.toString()
                )

                val berhasil = dbHelper.tambahMakeup(makeup)

                if (berhasil) {
                    Toast.makeText(
                        this,
                        "Produk berhasil ditambahkan!",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()
                } else {
                    Toast.makeText(
                        this,
                        "Gagal menyimpan produk!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}
