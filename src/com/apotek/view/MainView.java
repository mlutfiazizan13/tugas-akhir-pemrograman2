package com.apotek.view;

import com.apotek.model.User;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

/**
 * Menu utama aplikasi. Tampil setelah login berhasil dan menampilkan
 * identitas pengguna (nama &amp; NIM) serta navigasi ke fitur lain.
 */
public class MainView extends JFrame {

    private final User user;

    public MainView(User user) {
        this.user = user;

        setTitle("Menu Utama - Aplikasi Apotek");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 360);
        setLocationRelativeTo(null);

        add(buildHeader(), BorderLayout.NORTH);
        add(buildMenu(), BorderLayout.CENTER);
        add(buildFooter(), BorderLayout.SOUTH);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(0x1B7A57));
        header.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JLabel title = new JLabel("APLIKASI MANAJEMEN APOTEK");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));

        JLabel info = new JLabel("Login sebagai: "
                + user.getNamaLengkap() + " (" + user.getNim() + ")");
        info.setForeground(new Color(0xD7F0E4));

        header.add(title, BorderLayout.NORTH);
        header.add(info, BorderLayout.SOUTH);
        return header;
    }

    private JPanel buildMenu() {
        JPanel menu = new JPanel(new GridLayout(2, 1, 0, 14));
        menu.setBorder(BorderFactory.createEmptyBorder(28, 60, 28, 60));

        JButton btnObat = createMenuButton("Kelola Data Obat");
        btnObat.addActionListener(e -> openObat());

        JButton btnLaporan = createMenuButton("Laporan Data Obat");
        btnLaporan.addActionListener(e -> openLaporan());

        menu.add(btnObat);
        menu.add(btnLaporan);
        return menu;
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.PLAIN, 15));
        button.setBackground(new Color(0x2E7D5B));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        return button;
    }

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBorder(BorderFactory.createEmptyBorder(8, 20, 12, 20));

        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> logout());

        JLabel hint = new JLabel("Tugas Akhir Pemrograman 2 - UNPAM", SwingConstants.LEFT);
        hint.setForeground(Color.GRAY);

        footer.add(hint, BorderLayout.WEST);
        footer.add(btnLogout, BorderLayout.EAST);
        return footer;
    }

    private void openObat() {
        // Akan diarahkan ke ObatView setelah fitur CRUD dibuat.
        JOptionPane.showMessageDialog(this,
                "Fitur Kelola Data Obat akan segera tersedia.",
                "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void openLaporan() {
        // Akan diarahkan ke LaporanView setelah fitur laporan dibuat.
        JOptionPane.showMessageDialog(this,
                "Fitur Laporan akan segera tersedia.",
                "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Yakin ingin logout?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginView().setVisible(true);
        }
    }
}
