package com.apotek;

import com.apotek.view.LoginView;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Titik masuk aplikasi Apotek. Menampilkan form login terlebih dahulu.
 */
public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // pakai look and feel default bila gagal
        }

        SwingUtilities.invokeLater(() -> new LoginView().setVisible(true));
    }
}
