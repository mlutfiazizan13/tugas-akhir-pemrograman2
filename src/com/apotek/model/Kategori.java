package com.apotek.model;

/**
 * Model (POJO) untuk kategori/jenis obat.
 */
public class Kategori {

    private int idKategori;
    private String namaKategori;

    public Kategori() {
    }

    public Kategori(int idKategori, String namaKategori) {
        this.idKategori = idKategori;
        this.namaKategori = namaKategori;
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

    /** Ditampilkan pada JComboBox sehingga cukup memanggil toString(). */
    @Override
    public String toString() {
        return namaKategori;
    }
}
