package com.example.beautyinfo

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class EditProductActivity : Activity() {

    private lateinit var dbHelper: DatabaseHelper
    private var productId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_product)

        dbHelper = DatabaseHelper(this)

        productId = intent.getIntExtra("id", 0)

        val etNama = findViewById<EditText>(R.id.etEditNama)
        val etBrand = findViewById<EditText>(R.id.etEditBrand)
        val etKategori = findViewById<EditText>(R.id.etEditKategori)
        val etHarga = findViewById<EditText>(R.id.etEditHarga)
        val etShade = findViewById<EditText>(R.id.etEditShade)
        val etFinish = findViewById<EditText>(R.id.etEditFinish)
        val etDeskripsi = findViewById<EditText>(R.id.etEditDeskripsi)

        val btnUpdate = findViewById<Button>(R.id.btnUpdate)
        val btnDelete = findViewById<Button>(R.id.btnDelete)

        // Mengambil data produk berdasarkan ID
        val daftarMakeup = dbHelper.semuaMakeup()
        val makeup = daftarMakeup.find { it.id == productId }

        if (makeup == null) {
            Toast.makeText(
                this,
                "Produk tidak ditemukan!",
                Toast.LENGTH_SHORT
            ).show()
            finish()
            return
        }

        // Menampilkan data lama
        etNama.setText(makeup.namaProduk)
        etBrand.setText(makeup.brand)
        etKategori.setText(makeup.kategori)
        etHarga.setText(makeup.harga.toString())
        etShade.setText(makeup.shade)
        etFinish.setText(makeup.finish)
        etDeskripsi.setText(makeup.deskripsi)

        // Fungsi Update
        btnUpdate.setOnClickListener {

            if (etNama.text.isEmpty() ||
                etBrand.text.isEmpty() ||
                etKategori.text.isEmpty() ||
                etHarga.text.isEmpty()
            ) {
                Toast.makeText(
                    this,
                    "Lengkapi data produk terlebih dahulu!",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val harga = etHarga.text.toString().toIntOrNull()

            if (harga == null || harga <= 0) {
                Toast.makeText(
                    this,
                    "Masukkan harga yang valid!",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val makeupBaru = Makeup(
                id = productId,
                namaProduk = etNama.text.toString(),
                brand = etBrand.text.toString(),
                kategori = etKategori.text.toString(),
                harga = harga,
                shade = etShade.text.toString(),
                finish = etFinish.text.toString(),
                deskripsi = etDeskripsi.text.toString()
            )

            val berhasil = dbHelper.ubahMakeup(makeupBaru)

            if (berhasil) {
                Toast.makeText(
                    this,
                    "Produk berhasil diperbarui!",
                    Toast.LENGTH_SHORT
                ).show()
                finish()
            } else {
                Toast.makeText(
                    this,
                    "Gagal memperbarui produk!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // Fungsi Delete dengan konfirmasi
        btnDelete.setOnClickListener {

            AlertDialog.Builder(this)
                .setTitle("Hapus Produk")
                .setMessage("Apakah kamu yakin ingin menghapus produk ini?")
                .setPositiveButton("Hapus") { _, _ ->

                    val berhasil = dbHelper.hapusMakeup(productId)

                    if (berhasil) {
                        Toast.makeText(
                            this,
                            "Produk berhasil dihapus!",
                            Toast.LENGTH_SHORT
                        ).show()
                        finish()
                    } else {
                        Toast.makeText(
                            this,
                            "Gagal menghapus produk!",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }
}
