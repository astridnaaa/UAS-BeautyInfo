# BEAUTY INFO 

## 1. Identitas

- **Nama:** [Nama Lengkap]
- **NIM:** [Nomor Induk Mahasiswa]
- **Kelas:** [Kelas]
- **Program Studi:** [Program Studi]
- **Mata Kuliah:** [Nama Mata Kuliah]
- **Tahun Akademik:** 2026/2027

## 2. Deskripsi Aplikasi

BeautyInfo merupakan aplikasi mobile berbasis Android yang menyediakan informasi mengenai produk makeup. Aplikasi ini dibuat untuk membantu pengguna menyimpan, melihat, menambahkan, mengubah, dan menghapus informasi produk makeup.

Informasi produk yang dapat dikelola meliputi nama produk, brand, kategori, harga, shade, finish, dan deskripsi.

## 3. Latar Belakang

Banyaknya produk makeup dengan berbagai merek dan jenis membuat pengguna membutuhkan tempat untuk menyimpan informasi produk secara terorganisir. Oleh karena itu, BeautyInfo dikembangkan sebagai aplikasi sederhana untuk membantu pengelolaan informasi produk makeup.

## 4. Tujuan Aplikasi

- Mempermudah pencatatan informasi produk makeup.
- Menyediakan informasi produk dalam satu aplikasi.
- Menerapkan operasi CRUD pada aplikasi Android.
- Menerapkan penyimpanan data menggunakan database SQLite.

## 5. Teknologi yang Digunakan

- Bahasa Pemrograman: Kotlin
- Platform: Android
- IDE: Android Studio
- Database: SQLite
- Antarmuka: XML Layout

## 6. Fitur Aplikasi

BeautyInfo memiliki beberapa fitur utama:

1. Tambah Produk (Create): Menambahkan informasi produk makeup.
2. Lihat Produk (Read):Menampilkan daftar produk makeup yang tersimpan.
3. Edit Produk (Update): Mengubah informasi produk yang sudah tersimpan.
4. Hapus Produk (Delete): Menghapus produk dari database.

## 7. Struktur Database

Aplikasi menggunakan database SQLite dengan nama `BeautyInfo.db` dan tabel `makeup`.

| Nama Kolom | Tipe Data | Keterangan |
|---|---|---|
| id | INTEGER | Primary Key, Auto Increment |
| nama_produk | TEXT | Nama produk |
| brand | TEXT | Merek produk |
| kategori | TEXT | Kategori makeup |
| harga | INTEGER | Harga produk |
| shade | TEXT | Warna atau shade |
| finish | TEXT | Hasil akhir produk |
| deskripsi | TEXT | Deskripsi produk |

File SQL untuk membuat tabel tersedia di folder `database/database.sql`.

## 8. Struktur Repository

```text
UAS-BeautyInfo/
├── mobile/
│   └── BeautyInfo/
│       ├── app/
│       │   └── src/
│       │       └── main/
│       │           ├── java/
│       │           ├── res/
│       │           └── AndroidManifest.xml
│       ├── gradle/
│       ├── build.gradle.kts
│       ├── settings.gradle.kts
│       └── gradle.properties
├── database/
│   └── database.sql
├── screenshots/
└── README.md
```

## 9. Cara Menjalankan Aplikasi

1. Pastikan Android Studio sudah terpasang.
2. Clone atau download repository ini.
3. Buka folder project `BeautyInfo` melalui Android Studio.
4. Tunggu proses Gradle Sync selesai.
5. Hubungkan perangkat Android atau gunakan emulator.
6. Jalankan aplikasi melalui tombol Run.

## 10. Database

Database menggunakan SQLite sehingga penyimpanan data dilakukan secara lokal pada perangkat Android. Tabel akan dibuat secara otomatis ketika database pertama kali digunakan oleh aplikasi.

## 11. Tampilan Aplikasi

Dokumentasi screenshot aplikasi dapat dilihat pada folder `screenshots`.

