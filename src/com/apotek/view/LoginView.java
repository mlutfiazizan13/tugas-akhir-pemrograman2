package com.apotek.view;

import com.apotek.controller.AuthController;
import com.apotek.model.User;
import com.apotek.util.Validator;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;

/**
 * Form login sederhana yang tampil sebelum menu utama.
 */
public class LoginView extends JFrame {

    private final AuthController authController = new AuthController();
    private final JTextField txtUsername = new JTextField(18);
    private final JPasswordField txtPassword = new JPasswordField(18);

    public LoginView() {
        setTitle("Login - Aplikasi Apotek");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        add(buildHeader(), java.awt.BorderLayout.NORTH);
        add(buildForm(), java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel();
        header.setBackground(new Color(0x1B7A57));
        header.setPreferredSize(new Dimension(360, 90));
        header.setLayout(new GridBagLayout());

        JLabel title = new JLabel("APLIKASI APOTEK");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));

        JLabel subtitle = new JLabel("Manajemen Data Obat", SwingConstants.CENTER);
        subtitle.setForeground(new Color(0xD7F0E4));

        JPanel text = new JPanel(new GridBagLayout());
        text.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 0;
        text.add(title, c);
        c.gridy = 1;
        text.add(subtitle, c);
        header.add(text);
        return header;
    }

    private JPanel buildForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0;
        c.gridy = 0;
        form.add(new JLabel("Username"), c);
        c.gridx = 1;
        form.add(txtUsername, c);

        c.gridx = 0;
        c.gridy = 1;
        form.add(new JLabel("Password"), c);
        c.gridx = 1;
        form.add(txtPassword, c);

        JButton btnLogin = new JButton("Masuk");
        btnLogin.setBackground(new Color(0x1B7A57));
        btnLogin.setForeground(new Color(0x1B7A57));
        btnLogin.setFocusPainted(false);
        btnLogin.addActionListener(e -> doLogin());

        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 2;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(14, 6, 6, 6);
        form.add(btnLogin, c);

        // Tekan Enter pada field password = login
        txtPassword.addActionListener(e -> doLogin());
        return form;
    }

    private void doLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (!Validator.notEmpty(username) || !Validator.notEmpty(password)) {
            JOptionPane.showMessageDialog(this,
                    "Username dan password tidak boleh kosong.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            User user = authController.authenticate(username, password);
            if (user != null) {
                onLoginSuccess(user);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Username atau password salah.",
                        "Login Gagal", JOptionPane.ERROR_MESSAGE);
                txtPassword.setText("");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Terjadi kesalahan database:\n" + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Dipanggil saat login berhasil: tutup form login lalu buka menu utama.
     */
    private void onLoginSuccess(User user) {
        JOptionPane.showMessageDialog(this,
                "Selamat datang, " + user.getNamaLengkap() + "!",
                "Login Berhasil", JOptionPane.INFORMATION_MESSAGE);
        dispose();
        new MainView(user).setVisible(true);
    }
}
