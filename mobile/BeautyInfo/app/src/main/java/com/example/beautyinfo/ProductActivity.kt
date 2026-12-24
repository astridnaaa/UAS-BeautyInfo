package com.example.beautyinfo

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast

class ProductActivity : Activity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var lvMakeup: ListView
    private lateinit var btnAddProduct: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        dbHelper = DatabaseHelper(this)

        lvMakeup = findViewById(R.id.lvMakeup)
        btnAddProduct = findViewById(R.id.btnAddProduct)

        // Membuka halaman tambah produk
        btnAddProduct.setOnClickListener {
            val intent = Intent(this, AddProductActivity::class.java)
            startActivity(intent)
        }

        tampilkanMakeup()
    }

    private fun tampilkanMakeup() {

        val daftarMakeup = dbHelper.semuaMakeup()

        if (daftarMakeup.isEmpty()) {
            Toast.makeText(
                this,
                "Belum ada produk makeup.",
                Toast.LENGTH_SHORT
            ).show()
        }

        val dataTampilan = daftarMakeup.map { makeup ->
            "${makeup.namaProduk}\n" +
                    "Brand: ${makeup.brand}\n" +
                    "Kategori: ${makeup.kategori}\n" +
                    "Harga: Rp${makeup.harga}\n" +
                    "Shade: ${makeup.shade}\n" +
                    "Finish: ${makeup.finish}\n" +
                    "Deskripsi: ${makeup.deskripsi}"
        }

        // Adapter dengan warna teks yang lebih jelas
        val adapter = object : ArrayAdapter<String>(
            this,
            android.R.layout.simple_list_item_1,
            dataTampilan
        ) {

            override fun getView(
                position: Int,
                convertView: View?,
                parent: ViewGroup
            ): View {

                val view = super.getView(position, convertView, parent)

                val textView = view.findViewById<TextView>(
                    android.R.id.text1
                )

                // Memperjelas warna tulisan
                textView.setTextColor(
                    Color.parseColor("#3B2933")
                )

                // Mengatur ukuran tulisan
                textView.textSize = 15f

                // Mengatur jarak tulisan
                textView.setPadding(16, 16, 16, 16)

                return view
            }
        }

        lvMakeup.adapter = adapter

        // Membuka halaman edit ketika produk diklik
        lvMakeup.setOnItemClickListener { _, _, position, _ ->

            val produkDipilih = daftarMakeup[position]

            val intent = Intent(
                this,
                EditProductActivity::class.java
            )

            intent.putExtra("id", produkDipilih.id)

            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()

        if (::dbHelper.isInitialized && ::lvMakeup.isInitialized) {
            tampilkanMakeup()
        }
    }
}
