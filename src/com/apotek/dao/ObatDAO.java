package com.apotek.dao;

import com.apotek.config.DBConnection;
import com.apotek.model.Obat;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object untuk tabel {@code obat}.
 * Seluruh operasi memakai {@link PreparedStatement} (aman dari SQL Injection).
 */
public class ObatDAO {

    private static final String SELECT_BASE =
            "SELECT o.id, o.kode, o.nama, o.id_kategori, k.nama_kategori, "
            + "o.stok, o.harga, o.kedaluwarsa, o.keterangan "
            + "FROM obat o JOIN kategori k ON o.id_kategori = k.id_kategori ";

    /** Mengambil seluruh data obat (JOIN kategori) terurut berdasarkan kode. */
    public List<Obat> findAll() throws SQLException {
        String sql = SELECT_BASE + "ORDER BY o.kode";
        List<Obat> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    /**
     * Mencari obat berdasarkan kata kunci pada kode atau nama (case-insensitive).
     */
    public List<Obat> search(String keyword) throws SQLException {
        String sql = SELECT_BASE + "WHERE o.kode LIKE ? OR o.nama LIKE ? ORDER BY o.kode";
        List<Obat> list = new ArrayList<>();
        String like = "%" + keyword + "%";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, like);
            ps.setString(2, like);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    /** Menambah data obat baru. */
    public void insert(Obat o) throws SQLException {
        String sql = "INSERT INTO obat (kode, nama, id_kategori, stok, harga, kedaluwarsa, keterangan) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            bindCommon(ps, o);
            ps.executeUpdate();
        }
    }

    /** Memperbarui data obat berdasarkan id. */
    public void update(Obat o) throws SQLException {
        String sql = "UPDATE obat SET kode = ?, nama = ?, id_kategori = ?, stok = ?, "
                + "harga = ?, kedaluwarsa = ?, keterangan = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            bindCommon(ps, o);
            ps.setInt(8, o.getId());
            ps.executeUpdate();
        }
    }

    /** Menghapus data obat berdasarkan id. */
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM obat WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    /**
     * Mengecek apakah kode sudah dipakai obat lain.
     *
     * @param excludeId id yang dikecualikan (untuk mode ubah); gunakan 0 saat tambah.
     */
    public boolean isKodeExists(String kode, int excludeId) throws SQLException {
        String sql = "SELECT 1 FROM obat WHERE kode = ? AND id <> ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);
            ps.setInt(2, excludeId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private void bindCommon(PreparedStatement ps, Obat o) throws SQLException {
        ps.setString(1, o.getKode());
        ps.setString(2, o.getNama());
        ps.setInt(3, o.getIdKategori());
        ps.setInt(4, o.getStok());
        ps.setDouble(5, o.getHarga());
        ps.setDate(6, Date.valueOf(o.getKedaluwarsa()));
        ps.setString(7, o.getKeterangan());
    }

    private Obat mapRow(ResultSet rs) throws SQLException {
        return new Obat(
                rs.getInt("id"),
                rs.getString("kode"),
                rs.getString("nama"),
                rs.getInt("id_kategori"),
                rs.getString("nama_kategori"),
                rs.getInt("stok"),
                rs.getDouble("harga"),
                rs.getDate("kedaluwarsa").toString(),
                rs.getString("keterangan"));
    }
}
