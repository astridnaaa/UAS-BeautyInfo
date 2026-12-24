CREATE TABLE IF NOT EXISTS makeup (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nama_produk TEXT NOT NULL,
    brand TEXT NOT NULL,
    kategori TEXT NOT NULL,
    harga INTEGER,
    shade TEXT,
    finish TEXT,
    deskripsi TEXT
);
