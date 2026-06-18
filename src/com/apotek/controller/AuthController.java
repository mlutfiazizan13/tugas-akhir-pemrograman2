package com.apotek.controller;

import com.apotek.dao.UserDAO;
import com.apotek.model.User;

import java.sql.SQLException;

/**
 * Controller untuk proses autentikasi (jembatan View -> DAO).
 */
public class AuthController {

    private final UserDAO userDAO = new UserDAO();

    /**
     * Memproses percobaan login.
     *
     * @return {@link User} yang berhasil login, atau {@code null} bila gagal.
     * @throws SQLException bila terjadi kesalahan akses database.
     */
    public User authenticate(String username, String password) throws SQLException {
        return userDAO.login(username, password);
    }
}
