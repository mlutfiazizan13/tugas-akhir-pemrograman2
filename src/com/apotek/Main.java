package com.apotek;

import com.apotek.config.DBConnection;

import javax.swing.JOptionPane;
import javax.swing.UIManager;
import java.sql.Connection;

/**
 * Titik masuk aplikasi Apotek.
 *
 * <p>Pada tahap awal (scaffold) kelas ini hanya memverifikasi koneksi database.
 * Setelah fitur login dibuat, kelas ini akan menampilkan {@code LoginView}.</p>
 */
public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // pakai look and feel default bila gagal
        }

        try (Connection conn = DBConnection.getConnection()) {
            JOptionPane.showMessageDialog(null,
                    "Koneksi database berhasil.\nAplikasi Apotek siap dikembangkan.",
                    "Apotek", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Gagal terhubung ke database:\n" + ex.getMessage(),
                    "Apotek", JOptionPane.ERROR_MESSAGE);
        }
    }
}
