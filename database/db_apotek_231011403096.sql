-- =====================================================================
--  Aplikasi Apotek - Skema Database
--  Tugas Akhir Pemrograman 2 - Teknik Informatika UNPAM
--
--  Nama   : Muhamad Lutfi Azizan
--  NIM    : 231011403096
--  Objek  : Apotek - Obat (kode, nama, jenis, stok, harga, kadaluarsa)
--
--  Cara import:
--    mysql -u root -p < database/db_apotek_231011403096.sql
--  atau import melalui phpMyAdmin.
-- =====================================================================

CREATE DATABASE IF NOT EXISTS db_apotek_231011403096
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE db_apotek_231011403096;

-- Bersihkan tabel lama bila ada (urutan memperhatikan foreign key)
DROP TABLE IF EXISTS obat;
DROP TABLE IF EXISTS kategori;
DROP TABLE IF EXISTS user;

-- ---------------------------------------------------------------------
--  Tabel user : akun login aplikasi
-- ---------------------------------------------------------------------
CREATE TABLE user (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    username     VARCHAR(50)  NOT NULL UNIQUE,
    password     VARCHAR(100) NOT NULL,
    nama_lengkap VARCHAR(100) NOT NULL,
    nim          VARCHAR(20)  NOT NULL
);

-- Akun admin = identitas pemilik aplikasi (memuat NAMA & NIM)
INSERT INTO user (username, password, nama_lengkap, nim) VALUES
    ('admin', 'admin123', 'Muhamad Lutfi Azizan', '231011403096');

-- ---------------------------------------------------------------------
--  Tabel kategori : jenis obat (relasi antar-tabel / nilai plus)
-- ---------------------------------------------------------------------
CREATE TABLE kategori (
    id_kategori   INT AUTO_INCREMENT PRIMARY KEY,
    nama_kategori VARCHAR(50) NOT NULL UNIQUE
);

INSERT INTO kategori (nama_kategori) VALUES
    ('Tablet'),
    ('Sirup'),
    ('Kapsul'),
    ('Salep'),
    ('Tetes');

-- ---------------------------------------------------------------------
--  Tabel obat : data utama
--  Kolom "jenis" diwakili oleh id_kategori (FOREIGN KEY ke kategori).
-- ---------------------------------------------------------------------
CREATE TABLE obat (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    kode        VARCHAR(20)  NOT NULL UNIQUE,
    nama        VARCHAR(100) NOT NULL,
    id_kategori INT          NOT NULL,
    stok        INT          NOT NULL DEFAULT 0,
    harga       DECIMAL(12,2) NOT NULL DEFAULT 0,
    kadaluarsa  DATE         NOT NULL,
    keterangan  VARCHAR(150) DEFAULT NULL,
    CONSTRAINT fk_obat_kategori
        FOREIGN KEY (id_kategori) REFERENCES kategori (id_kategori)
        ON UPDATE CASCADE ON DELETE RESTRICT
);

-- Minimal 10 data buatan sendiri. Baris pertama memuat NAMA & NIM
-- pemilik aplikasi pada kolom keterangan (bukti orisinalitas).
INSERT INTO obat (kode, nama, id_kategori, stok, harga, kadaluarsa, keterangan) VALUES
    ('OBT001', 'Paracetamol 500mg', 1, 150, 5000.00,  '2027-05-31', 'Dibuat oleh Muhamad Lutfi Azizan - 231011403096'),
    ('OBT002', 'Amoxicillin 500mg',  3, 80,  12000.00, '2026-11-30', 'Antibiotik, resep dokter'),
    ('OBT003', 'OBH Combi Batuk',    2, 40,  18500.00, '2026-09-15', 'Obat batuk berdahak'),
    ('OBT004', 'Vitamin C 1000mg',   1, 200, 8000.00,  '2028-01-31', 'Suplemen daya tahan tubuh'),
    ('OBT005', 'Bodrex Migra',       1, 60,  9500.00,  '2027-03-20', 'Pereda sakit kepala'),
    ('OBT006', 'Betadine Salep',     4, 35,  22000.00, '2027-12-01', 'Antiseptik luka'),
    ('OBT007', 'Insto Tetes Mata',   5, 25,  15000.00, '2026-08-10', 'Pelega mata merah'),
    ('OBT008', 'Promag Tablet',      1, 120, 7500.00,  '2027-07-25', 'Obat maag'),
    ('OBT009', 'Antimo Anak Sirup',  2, 30,  11000.00, '2026-10-05', 'Anti mabuk perjalanan'),
    ('OBT010', 'Mylanta Cair',       2, 18,  26000.00, '2026-06-30', 'Stok menipis - segera restock'),
    ('OBT011', 'Diapet Kapsul',      3, 90,  10500.00, '2027-02-14', 'Obat diare'),
    ('OBT012', 'Counterpain Salep',  4, 45,  28000.00, '2028-04-18', 'Pereda nyeri otot');

-- =====================================================================
--  Verifikasi cepat (opsional):
--    SELECT o.kode, o.nama, k.nama_kategori AS jenis, o.stok, o.harga, o.kadaluarsa
--    FROM obat o JOIN kategori k ON o.id_kategori = k.id_kategori;
-- =====================================================================
