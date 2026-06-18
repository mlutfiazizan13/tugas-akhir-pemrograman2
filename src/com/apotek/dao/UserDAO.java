package com.apotek.dao;

import com.apotek.config.DBConnection;
import com.apotek.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Data Access Object untuk tabel {@code user}.
 * Seluruh query memakai {@link PreparedStatement} (aman dari SQL Injection).
 */
public class UserDAO {

    /**
     * Mencari user berdasarkan username dan password.
     *
     * @return objek {@link User} bila cocok, atau {@code null} bila tidak ada.
     */
    public User login(String username, String password) throws SQLException {
        String sql = "SELECT id, username, password, nama_lengkap, nim "
                + "FROM user WHERE username = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("password"),
                            rs.getString("nama_lengkap"),
                            rs.getString("nim"));
                }
            }
        }
        return null;
    }
}
