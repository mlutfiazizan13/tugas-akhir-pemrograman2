# Aplikasi Apotek — Manajemen Data Obat

Aplikasi desktop **Java Swing + MySQL** untuk mengelola data obat pada sebuah apotek.
Dibuat sebagai **Tugas Akhir Pemrograman 2**, Program Studi Teknik Informatika,
Universitas Pamulang (UNPAM).

---

## Identitas

| | |
|---|---|
| **Nama** | Muhamad Lutfi Azizan |
| **NIM** | 231011403096 |
| **Objek / Domain** | Apotek — Obat (kode, nama, jenis, stok, harga, kadaluarsa) |
| **Database** | `db_apotek_231011403096` |

---

## Teknologi & Arsitektur

- **Bahasa & GUI:** Java + Swing (proyek NetBeans, berbasis Ant)
- **Database:** MySQL diakses via **JDBC + `PreparedStatement`** (aman dari SQL Injection)
- **Pola arsitektur:** **MVC + DAO**
  - `model/` — POJO (`Obat`, `Kategori`, `User`)
  - `dao/` — akses database (`ObatDAO`, `KategoriDAO`, `UserDAO`)
  - `controller/` — penghubung View ↔ DAO (`ObatController`, `AuthController`)
  - `view/` — antarmuka Swing (`LoginView`, `MainView`, `ObatView`, `LaporanView`)
  - `config/` — `DBConnection` (konfigurasi koneksi terpusat)
  - `util/` — `Validator` (validasi input)

---

## Fitur

- 🔐 **Login** sederhana sebelum menu utama
- 📋 **CRUD** data obat: **Tambah, Lihat (tabel), Ubah, Hapus**
- 🔎 **Pencarian** (berdasarkan kode/nama) dan **pengurutan** (klik judul kolom)
- ✅ **Validasi input** (tidak boleh kosong, tipe angka/tanggal benar, kode unik)
- 🧾 **Laporan** daftar obat lengkap dengan rekapitulasi dan **fungsi cetak**
- 🔗 **Relasi antar-tabel** (`obat` → `kategori`) sebagai nilai tambah
- 🟥 Penyorotan stok menipis & 🟨 obat mendekati kadaluarsa pada laporan

---

## Struktur Proyek

```
apotek/
├── build.xml, manifest.mf, nbproject/   # proyek NetBeans (Ant)
├── lib/mysql-connector-j-8.4.0.jar       # driver JDBC
├── database/db_apotek_231011403096.sql   # skema + data awal (>= 10 data)
├── docs/screenshots/                     # screenshot aplikasi
└── src/com/apotek/
    ├── Main.java
    ├── config/   DBConnection.java
    ├── model/    Obat.java, Kategori.java, User.java
    ├── dao/      ObatDAO.java, KategoriDAO.java, UserDAO.java
    ├── controller/ ObatController.java, AuthController.java
    ├── view/     LoginView.java, MainView.java, ObatView.java, LaporanView.java
    └── util/     Validator.java
```

---

## Cara Menjalankan

### 1. Siapkan database

Pastikan MySQL berjalan (mis. melalui XAMPP), lalu import skema:

```bash
mysql -u root -p < database/db_apotek_231011403096.sql
```

> Atau import file `database/db_apotek_231011403096.sql` melalui **phpMyAdmin**.
> Skrip ini otomatis membuat database `db_apotek_231011403096` beserta data awal
> (5 kategori, 12 data obat, dan akun admin).

### 2. Sesuaikan koneksi (bila perlu)

Konfigurasi koneksi ada di satu tempat: `src/com/apotek/config/DBConnection.java`.
Nilai bawaan:

```
host     : localhost     port : 3306
user     : root          password : root
database : db_apotek_231011403096
```

Ubah `USER` / `PASSWORD` bila MySQL Anda berbeda.

### 3. Jalankan aplikasi

**Lewat NetBeans (disarankan):** buka folder proyek di NetBeans → klik kanan
proyek → **Run** (driver MySQL sudah terdaftar di `lib/`).

**Lewat terminal (tanpa NetBeans):**

```bash
# kompilasi
javac -cp "lib/mysql-connector-j-8.4.0.jar" -d build/classes (daftar file .java di src)

# jalankan  (Windows pakai ';' sebagai pemisah classpath, Linux/Mac pakai ':')
java -cp "build/classes;lib/mysql-connector-j-8.4.0.jar" com.apotek.Main
```

### 4. Login

| Username | Password |
|----------|----------|
| `admin`  | `admin123` |

---

## Bukti Orisinalitas

- Nama database memuat NIM: **`db_apotek_231011403096`**.
- Terdapat data yang memuat **nama & NIM** pemilik (kolom `keterangan` pada obat
  pertama, dan akun `admin` dengan `nama_lengkap` + `nim`).
- Berisi **12 data obat** buatan sendiri (minimal 10).

---

## Screenshot

> Letakkan gambar pada `docs/screenshots/` lalu tautkan di sini.

| Login | Menu Utama |
|-------|-----------|
| ![Login](docs/screenshots/login.png) | ![Menu](docs/screenshots/menu.png) |

| Kelola Obat | Laporan |
|-------------|---------|
| ![CRUD](docs/screenshots/crud-obat.png) | ![Laporan](docs/screenshots/laporan.png) |
