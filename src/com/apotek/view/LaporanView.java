package com.apotek.view;

import com.apotek.controller.ObatController;
import com.apotek.model.Obat;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.print.PrinterException;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

/**
 * Laporan daftar seluruh obat: menampilkan rekap, menyorot stok menipis dan
 * obat mendekati kedaluwarsa, serta menyediakan fungsi cetak.
 */
public class LaporanView extends JFrame {

    private static final int BATAS_STOK_MENIPIS = 20;
    private static final long HARI_MENDEKATI_KEDALUWARSA = 90;

    private static final String[] COLUMNS = {
            "Kode", "Nama Obat", "Jenis", "Stok", "Harga", "Kedaluwarsa", "Keterangan"
    };

    private final ObatController controller = new ObatController();
    private final DefaultTableModel tableModel;
    private final JTable table;
    private List<Obat> data;

    public LaporanView() {
        setTitle("Laporan Data Obat");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(880, 540);
        setLocationRelativeTo(null);

        tableModel = new DefaultTableModel(COLUMNS, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.getTableHeader().setReorderingAllowed(false);
        table.setDefaultRenderer(Object.class, new HighlightRenderer());

        add(buildHeader(), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buildFooter(), BorderLayout.SOUTH);

        loadData();
    }

    private JLabel buildHeader() {
        JLabel header = new JLabel("  LAPORAN DAFTAR OBAT - APOTEK", JLabel.LEFT);
        header.setOpaque(true);
        header.setBackground(new Color(0x1B7A57));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("SansSerif", Font.BOLD, 16));
        header.setBorder(BorderFactory.createEmptyBorder(12, 8, 12, 8));
        return header;
    }

    private final JLabel lblTotalItem = new JLabel();
    private final JLabel lblTotalStok = new JLabel();
    private final JLabel lblTotalNilai = new JLabel();

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new BorderLayout());

        JPanel summary = new JPanel(new GridLayout(3, 1, 0, 2));
        summary.setBorder(BorderFactory.createTitledBorder("Rekapitulasi"));
        summary.add(lblTotalItem);
        summary.add(lblTotalStok);
        summary.add(lblTotalNilai);

        JPanel actions = new JPanel(new GridLayout(2, 1, 0, 8));
        actions.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JButton btnCetak = new JButton("Cetak Laporan");
        btnCetak.addActionListener(e -> cetak());
        JButton btnTutup = new JButton("Tutup");
        btnTutup.addActionListener(e -> dispose());
        actions.add(btnCetak);
        actions.add(btnTutup);

        JLabel legend = new JLabel(
                "Keterangan warna: merah = stok menipis (< " + BATAS_STOK_MENIPIS
                + "), kuning = mendekati kedaluwarsa (<= " + HARI_MENDEKATI_KEDALUWARSA + " hari)");
        legend.setForeground(Color.DARK_GRAY);
        legend.setBorder(BorderFactory.createEmptyBorder(4, 8, 6, 8));

        footer.add(summary, BorderLayout.CENTER);
        footer.add(actions, BorderLayout.EAST);
        footer.add(legend, BorderLayout.SOUTH);
        return footer;
    }

    private void loadData() {
        try {
            data = controller.getAllObat();
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Gagal memuat data:\n" + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        tableModel.setRowCount(0);
        int totalStok = 0;
        double totalNilai = 0;
        for (Obat o : data) {
            tableModel.addRow(new Object[]{
                    o.getKode(), o.getNama(), o.getNamaKategori(), o.getStok(),
                    String.format("%,.0f", o.getHarga()), o.getKedaluwarsa(), o.getKeterangan()
            });
            totalStok += o.getStok();
            totalNilai += o.getStok() * o.getHarga();
        }

        lblTotalItem.setText("Jumlah jenis obat : " + data.size() + " item");
        lblTotalStok.setText("Total stok        : " + totalStok + " unit");
        lblTotalNilai.setText("Total nilai stok  : Rp " + String.format("%,.0f", totalNilai));
    }

    private void cetak() {
        try {
            MessageFormat header = new MessageFormat("Laporan Daftar Obat - Apotek");
            MessageFormat footer = new MessageFormat("Halaman {0}");
            boolean printed = table.print(JTable.PrintMode.FIT_WIDTH, header, footer);
            if (!printed) {
                JOptionPane.showMessageDialog(this, "Pencetakan dibatalkan.");
            }
        } catch (PrinterException ex) {
            JOptionPane.showMessageDialog(this,
                    "Gagal mencetak:\n" + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean isStokMenipis(Obat o) {
        return o.getStok() < BATAS_STOK_MENIPIS;
    }

    private boolean isMendekatiKedaluwarsa(Obat o) {
        try {
            LocalDate exp = LocalDate.parse(o.getKedaluwarsa());
            long sisaHari = java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), exp);
            return sisaHari <= HARI_MENDEKATI_KEDALUWARSA;
        } catch (DateTimeParseException ex) {
            return false;
        }
    }

    /** Renderer untuk menyorot baris stok menipis / mendekati kedaluwarsa. */
    private class HighlightRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable tbl, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            Component cell = super.getTableCellRendererComponent(
                    tbl, value, isSelected, hasFocus, row, column);

            if (!isSelected && data != null && row < data.size()) {
                Obat o = data.get(tbl.convertRowIndexToModel(row));
                if (isStokMenipis(o)) {
                    cell.setBackground(new Color(0xFFD6D6));
                } else if (isMendekatiKedaluwarsa(o)) {
                    cell.setBackground(new Color(0xFFF4C2));
                } else {
                    cell.setBackground(Color.WHITE);
                }
            }
            if (cell instanceof JComponent) {
                ((JComponent) cell).setOpaque(true);
            }
            return cell;
        }
    }
}
