package com.apotek.model;

/**
 * Model (POJO) untuk data obat.
 *
 * <p>{@code namaKategori} diisi dari hasil JOIN ke tabel kategori dan hanya
 * dipakai untuk tampilan (tidak disimpan langsung ke tabel obat).</p>
 */
public class Obat {

    private int id;
    private String kode;
    private String nama;
    private int idKategori;
    private String namaKategori;
    private int stok;
    private double harga;
    private String kedaluwarsa; // format yyyy-MM-dd
    private String keterangan;

    public Obat() {
    }

    public Obat(int id, String kode, String nama, int idKategori, String namaKategori,
                int stok, double harga, String kedaluwarsa, String keterangan) {
        this.id = id;
        this.kode = kode;
        this.nama = nama;
        this.idKategori = idKategori;
        this.namaKategori = namaKategori;
        this.stok = stok;
        this.harga = harga;
        this.kedaluwarsa = kedaluwarsa;
        this.keterangan = keterangan;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getKode() {
        return kode;
    }

    public void setKode(String kode) {
        this.kode = kode;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getIdKategori() {
        return idKategori;
    }

    public void setIdKategori(int idKategori) {
        this.idKategori = idKategori;
    }

    public String getNamaKategori() {
        return namaKategori;
    }

    public void setNamaKategori(String namaKategori) {
        this.namaKategori = namaKategori;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public String getKedaluwarsa() {
        return kedaluwarsa;
    }

    public void setKedaluwarsa(String kedaluwarsa) {
        this.kedaluwarsa = kedaluwarsa;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }
}
