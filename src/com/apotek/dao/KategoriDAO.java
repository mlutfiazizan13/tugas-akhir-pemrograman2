package com.apotek.dao;

import com.apotek.config.DBConnection;
import com.apotek.model.Kategori;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object untuk tabel {@code kategori}.
 */
public class KategoriDAO {

    /** Mengambil seluruh kategori (untuk mengisi dropdown jenis obat). */
    public List<Kategori> findAll() throws SQLException {
        String sql = "SELECT id_kategori, nama_kategori FROM kategori ORDER BY nama_kategori";
        List<Kategori> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Kategori(
                        rs.getInt("id_kategori"),
                        rs.getString("nama_kategori")));
            }
        }
        return list;
    }
}
