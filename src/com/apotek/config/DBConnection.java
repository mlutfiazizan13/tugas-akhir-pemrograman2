package com.apotek.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Pusat konfigurasi koneksi database (JDBC ke MySQL).
 *
 * <p>Seluruh DAO mengambil koneksi melalui {@link #getConnection()} sehingga
 * kredensial hanya ditulis di satu tempat. Ubah nilai di bawah ini bila
 * konfigurasi MySQL Anda berbeda.</p>
 */
public final class DBConnection {

    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DB_NAME = "db_apotek_231011403096";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    private static final String URL =
            "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB_NAME
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta";

    private DBConnection() {
    }

    /**
     * Membuka koneksi baru ke database.
     *
     * @return koneksi MySQL yang siap dipakai
     * @throws SQLException bila driver tidak ditemukan atau koneksi gagal
     */
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            throw new SQLException(
                    "Driver MySQL (mysql-connector-j) tidak ditemukan di classpath.", ex);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
