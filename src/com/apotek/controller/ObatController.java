package com.apotek.controller;

import com.apotek.dao.KategoriDAO;
import com.apotek.dao.ObatDAO;
import com.apotek.model.Kategori;
import com.apotek.model.Obat;

import java.sql.SQLException;
import java.util.List;

/**
 * Controller untuk fitur pengelolaan data obat (jembatan View -> DAO).
 */
public class ObatController {

    private final ObatDAO obatDAO = new ObatDAO();
    private final KategoriDAO kategoriDAO = new KategoriDAO();

    public List<Obat> getAllObat() throws SQLException {
        return obatDAO.findAll();
    }

    public List<Obat> cariObat(String keyword) throws SQLException {
        return obatDAO.search(keyword);
    }

    public List<Kategori> getAllKategori() throws SQLException {
        return kategoriDAO.findAll();
    }

    public void tambahObat(Obat obat) throws SQLException {
        obatDAO.insert(obat);
    }

    public void ubahObat(Obat obat) throws SQLException {
        obatDAO.update(obat);
    }

    public void hapusObat(int id) throws SQLException {
        obatDAO.delete(id);
    }

    public boolean isKodeDipakai(String kode, int excludeId) throws SQLException {
        return obatDAO.isKodeExists(kode, excludeId);
    }
}
