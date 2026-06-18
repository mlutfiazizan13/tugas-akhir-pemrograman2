package com.apotek.view;

import com.apotek.controller.ObatController;
import com.apotek.model.Kategori;
import com.apotek.model.Obat;
import com.apotek.util.Validator;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Form pengelolaan data obat: menampilkan tabel serta menyediakan
 * operasi Tambah, Ubah, dan Hapus dengan validasi input.
 */
public class ObatView extends JFrame {

    private final ObatController controller = new ObatController();

    private final DefaultTableModel tableModel;
    private final JTable table;
    private List<Obat> tableData = new ArrayList<>();

    private final JTextField txtKode = new JTextField();
    private final JTextField txtNama = new JTextField();
    private final JComboBox<Kategori> cmbKategori = new JComboBox<>();
    private final JTextField txtStok = new JTextField();
    private final JTextField txtHarga = new JTextField();
    private final JTextField txtKedaluwarsa = new JTextField();
    private final JTextField txtKeterangan = new JTextField();

    private final JTextField txtCari = new JTextField(20);

    private int selectedId = 0; // 0 = belum ada baris terpilih

    private static final String[] COLUMNS = {
            "Kode", "Nama Obat", "Jenis", "Stok", "Harga", "Kedaluwarsa", "Keterangan"
    };

    public ObatView() {
        setTitle("Kelola Data Obat");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 560);
        setLocationRelativeTo(null);

        tableModel = new DefaultTableModel(COLUMNS, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setReorderingAllowed(false);
        table.setAutoCreateRowSorter(true); // klik header kolom untuk mengurutkan
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFormFromSelection();
            }
        });

        add(buildTopPanel(), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buildFormPanel(), BorderLayout.SOUTH);

        loadKategori();
        loadData();
    }

    private JPanel buildTopPanel() {
        JPanel top = new JPanel(new BorderLayout());

        JLabel header = new JLabel("  Daftar Obat", JLabel.LEFT);
        header.setOpaque(true);
        header.setBackground(new Color(0x1B7A57));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("SansSerif", Font.BOLD, 16));
        header.setBorder(BorderFactory.createEmptyBorder(10, 8, 10, 8));

        JPanel searchBar = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 6, 6));
        searchBar.add(new JLabel("Cari (kode / nama):"));
        searchBar.add(txtCari);

        JButton btnCari = new JButton("Cari");
        btnCari.addActionListener(e -> doSearch());
        txtCari.addActionListener(e -> doSearch());

        JButton btnReset = new JButton("Tampilkan Semua");
        btnReset.addActionListener(e -> {
            txtCari.setText("");
            loadData();
        });

        searchBar.add(btnCari);
        searchBar.add(btnReset);
        searchBar.add(new JLabel("  (klik judul kolom untuk mengurutkan)"));

        top.add(header, BorderLayout.NORTH);
        top.add(searchBar, BorderLayout.SOUTH);
        return top;
    }

    private void doSearch() {
        String keyword = txtCari.getText().trim();
        if (keyword.isEmpty()) {
            loadData();
            return;
        }
        try {
            refreshTable(controller.cariObat(keyword));
        } catch (SQLException ex) {
            showDbError(ex);
        }
    }

    private JPanel buildFormPanel() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Form Data Obat"));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        addField(form, c, 0, 0, "Kode", txtKode);
        addField(form, c, 2, 0, "Nama Obat", txtNama);
        addField(form, c, 0, 1, "Jenis", cmbKategori);
        addField(form, c, 2, 1, "Stok", txtStok);
        addField(form, c, 0, 2, "Harga", txtHarga);
        addField(form, c, 2, 2, "Kedaluwarsa (yyyy-MM-dd)", txtKedaluwarsa);

        // Keterangan: label di kolom 0, field membentang kolom 1..3
        c.gridx = 0;
        c.gridy = 3;
        c.gridwidth = 1;
        c.weightx = 0;
        form.add(new JLabel("Keterangan"), c);
        c.gridx = 1;
        c.gridwidth = 3;
        c.weightx = 1;
        form.add(txtKeterangan, c);

        // Baris tombol membentang seluruh lebar
        c.gridx = 0;
        c.gridy = 4;
        c.gridwidth = 4;
        form.add(buildButtons(), c);
        return form;
    }

    private JPanel buildButtons() {
        JPanel buttons = new JPanel(new GridLayout(1, 4, 8, 0));
        buttons.setBorder(BorderFactory.createEmptyBorder(8, 0, 2, 0));

        JButton btnTambah = new JButton("Tambah");
        btnTambah.addActionListener(e -> tambah());

        JButton btnUbah = new JButton("Ubah");
        btnUbah.addActionListener(e -> ubah());

        JButton btnHapus = new JButton("Hapus");
        btnHapus.addActionListener(e -> hapus());

        JButton btnBersih = new JButton("Bersihkan");
        btnBersih.addActionListener(e -> clearForm());

        buttons.add(btnTambah);
        buttons.add(btnUbah);
        buttons.add(btnHapus);
        buttons.add(btnBersih);
        return buttons;
    }

    private void addField(JPanel panel, GridBagConstraints c, int x, int y,
                          String label, java.awt.Component field) {
        c.gridx = x;
        c.gridy = y;
        c.gridwidth = 1;
        c.weightx = 0;
        panel.add(new JLabel(label), c);
        c.gridx = x + 1;
        c.weightx = 1;
        panel.add(field, c);
    }

    // ------------------------------------------------------------------ data

    private void loadKategori() {
        try {
            cmbKategori.removeAllItems();
            for (Kategori k : controller.getAllKategori()) {
                cmbKategori.addItem(k);
            }
        } catch (SQLException ex) {
            showDbError(ex);
        }
    }

    private void loadData() {
        try {
            tableData = controller.getAllObat();
            refreshTable(tableData);
        } catch (SQLException ex) {
            showDbError(ex);
        }
    }

    /** Mengisi ulang tabel dari daftar obat (dipakai juga oleh fitur pencarian). */
    void refreshTable(List<Obat> data) {
        tableData = data;
        tableModel.setRowCount(0);
        for (Obat o : data) {
            tableModel.addRow(new Object[]{
                    o.getKode(),
                    o.getNama(),
                    o.getNamaKategori(),
                    o.getStok(),
                    String.format("%,.0f", o.getHarga()),
                    o.getKedaluwarsa(),
                    o.getKeterangan()
            });
        }
        clearForm();
    }

    private void fillFormFromSelection() {
        int viewRow = table.getSelectedRow();
        if (viewRow < 0) {
            return;
        }
        // Konversi indeks tampilan -> indeks model (karena tabel bisa diurutkan).
        int row = table.convertRowIndexToModel(viewRow);
        if (row < 0 || row >= tableData.size()) {
            return;
        }
        Obat o = tableData.get(row);
        selectedId = o.getId();
        txtKode.setText(o.getKode());
        txtNama.setText(o.getNama());
        selectKategori(o.getIdKategori());
        txtStok.setText(String.valueOf(o.getStok()));
        txtHarga.setText(String.valueOf(o.getHarga()));
        txtKedaluwarsa.setText(o.getKedaluwarsa());
        txtKeterangan.setText(o.getKeterangan() == null ? "" : o.getKeterangan());
    }

    private void selectKategori(int idKategori) {
        for (int i = 0; i < cmbKategori.getItemCount(); i++) {
            if (cmbKategori.getItemAt(i).getIdKategori() == idKategori) {
                cmbKategori.setSelectedIndex(i);
                return;
            }
        }
    }

    // ------------------------------------------------------------------ CRUD

    private void tambah() {
        Obat o = readAndValidateForm(0);
        if (o == null) {
            return;
        }
        try {
            controller.tambahObat(o);
            JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan.");
            loadData();
        } catch (SQLException ex) {
            showDbError(ex);
        }
    }

    private void ubah() {
        if (selectedId == 0) {
            JOptionPane.showMessageDialog(this,
                    "Pilih data pada tabel terlebih dahulu.",
                    "Ubah", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Obat o = readAndValidateForm(selectedId);
        if (o == null) {
            return;
        }
        o.setId(selectedId);
        try {
            controller.ubahObat(o);
            JOptionPane.showMessageDialog(this, "Data berhasil diubah.");
            loadData();
        } catch (SQLException ex) {
            showDbError(ex);
        }
    }

    private void hapus() {
        if (selectedId == 0) {
            JOptionPane.showMessageDialog(this,
                    "Pilih data pada tabel terlebih dahulu.",
                    "Hapus", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Yakin ingin menghapus obat \"" + txtNama.getText() + "\"?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            controller.hapusObat(selectedId);
            JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
            loadData();
        } catch (SQLException ex) {
            showDbError(ex);
        }
    }

    /**
     * Membaca form, memvalidasi seluruh input, dan mengembalikan objek Obat.
     *
     * @param excludeId id yang dikecualikan saat cek keunikan kode (0 = tambah).
     * @return Obat valid, atau {@code null} bila ada input yang tidak valid.
     */
    private Obat readAndValidateForm(int excludeId) {
        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();
        Kategori kategori = (Kategori) cmbKategori.getSelectedItem();
        String stok = txtStok.getText().trim();
        String harga = txtHarga.getText().trim();
        String kedaluwarsa = txtKedaluwarsa.getText().trim();
        String keterangan = txtKeterangan.getText().trim();

        if (!Validator.notEmpty(kode)) {
            return warn("Kode tidak boleh kosong.", txtKode);
        }
        if (!Validator.notEmpty(nama)) {
            return warn("Nama obat tidak boleh kosong.", txtNama);
        }
        if (kategori == null) {
            return warn("Jenis (kategori) harus dipilih.", cmbKategori);
        }
        if (!Validator.isNonNegativeInteger(stok)) {
            return warn("Stok harus berupa angka bulat >= 0.", txtStok);
        }
        if (!Validator.isNonNegativeDecimal(harga)) {
            return warn("Harga harus berupa angka >= 0.", txtHarga);
        }
        if (!Validator.isValidDate(kedaluwarsa)) {
            return warn("Kedaluwarsa harus berformat yyyy-MM-dd (mis. 2027-05-31).", txtKedaluwarsa);
        }

        try {
            if (controller.isKodeDipakai(kode, excludeId)) {
                return warn("Kode \"" + kode + "\" sudah dipakai obat lain.", txtKode);
            }
        } catch (SQLException ex) {
            showDbError(ex);
            return null;
        }

        Obat o = new Obat();
        o.setKode(kode);
        o.setNama(nama);
        o.setIdKategori(kategori.getIdKategori());
        o.setStok(Integer.parseInt(stok));
        o.setHarga(Double.parseDouble(harga));
        o.setKedaluwarsa(kedaluwarsa);
        o.setKeterangan(keterangan.isEmpty() ? null : keterangan);
        return o;
    }

    private Obat warn(String message, java.awt.Component focus) {
        JOptionPane.showMessageDialog(this, message, "Validasi", JOptionPane.WARNING_MESSAGE);
        focus.requestFocus();
        return null;
    }

    private void clearForm() {
        selectedId = 0;
        txtKode.setText("");
        txtNama.setText("");
        if (cmbKategori.getItemCount() > 0) {
            cmbKategori.setSelectedIndex(0);
        }
        txtStok.setText("");
        txtHarga.setText("");
        txtKedaluwarsa.setText("");
        txtKeterangan.setText("");
        table.clearSelection();
    }

    private void showDbError(SQLException ex) {
        JOptionPane.showMessageDialog(this,
                "Terjadi kesalahan database:\n" + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
    }
}
