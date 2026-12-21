// TAMPILAN GUI - dipakai untuk demo aplikasi, logika tetap di package service dan model
package com.kelompok4.motocare.gui;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 * Warna, huruf, dan pembuat komponen yang dipakai semua halaman GUI,
 * supaya tampilan seragam dan tiap halaman cukup memanggil method di sini.
 */
public final class Gaya {

    public static final Color NAVY = new Color(0x1B263B);
    public static final Color NAVY_HOVER = new Color(0x2B3A55);
    public static final Color ORANYE = new Color(0xEA580C);
    public static final Color ORANYE_MUDA = new Color(0xFFEDD5);
    public static final Color LATAR = new Color(0xF3F4F6);
    public static final Color TEKS = new Color(0x111827);
    public static final Color ABU = new Color(0x6B7280);
    public static final Color GARIS = new Color(0xE5E7EB);

    public static final Font JUDUL = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font SUBJUDUL = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font NORMAL = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font TEBAL = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font MONO = new Font("Consolas", Font.PLAIN, 14);

    private Gaya() {
    }

    public static void terapkan() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Tema bawaan dipakai: " + e.getMessage());
        }
        for (Object kunci : UIManager.getLookAndFeelDefaults().keySet().toArray()) {
            if (kunci.toString().endsWith(".font")) {
                UIManager.put(kunci, NORMAL);
            }
        }
    }

    public static JLabel label(String teks) {
        JLabel label = new JLabel(teks);
        label.setFont(TEBAL);
        label.setForeground(ABU);
        return label;
    }

    public static JTextField field() {
        JTextField field = new JTextField();
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GARIS), BorderFactory.createEmptyBorder(7, 9, 7, 9)));
        return field;
    }

    public static JButton tombol(String teks, Color warna) {
        JButton tombol = new JButton(teks);
        tombol.setFont(TEBAL);
        tombol.setBackground(warna);
        tombol.setForeground(Color.WHITE);
        tombol.setFocusPainted(false);
        tombol.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        tombol.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return tombol;
    }

    public static JPanel kartu(String judul, Component isi) {
        JPanel kartu = new JPanel(new java.awt.BorderLayout(0, 12));
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GARIS), BorderFactory.createEmptyBorder(16, 18, 18, 18)));
        JLabel lblJudul = new JLabel(judul);
        lblJudul.setFont(SUBJUDUL);
        lblJudul.setForeground(NAVY);
        kartu.add(lblJudul, java.awt.BorderLayout.NORTH);
        kartu.add(isi, java.awt.BorderLayout.CENTER);
        return kartu;
    }

    public static JPanel formulir(JComponent... komponen) {
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints posisi = new GridBagConstraints();
        posisi.gridx = 0;
        posisi.fill = GridBagConstraints.HORIZONTAL;
        posisi.weightx = 1;
        for (int i = 0; i < komponen.length; i++) {
            boolean label = komponen[i] instanceof JLabel;
            posisi.gridy = i;
            posisi.insets = new Insets(label ? 4 : 0, 0, label ? 4 : 10, 0);
            form.add(komponen[i], posisi);
        }
        posisi.gridy = komponen.length;
        posisi.weighty = 1;
        form.add(new JLabel(), posisi);
        return form;
    }

    public static DefaultTableModel modelTabel(String... kolom) {
        return new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int baris, int kolom) {
                return false;
            }
        };
    }

    public static JTable tabel(DefaultTableModel model) {
        JTable tabel = new JTable(model);
        tabel.setRowHeight(32);
        tabel.setFont(NORMAL);
        tabel.setGridColor(GARIS);
        tabel.setShowVerticalLines(false);
        tabel.setSelectionBackground(ORANYE_MUDA);
        tabel.setSelectionForeground(TEKS);
        tabel.setFillsViewportHeight(true);
        tabel.getTableHeader().setReorderingAllowed(false);
        DefaultTableCellRenderer kepala = new DefaultTableCellRenderer();
        kepala.setBackground(NAVY);
        kepala.setForeground(Color.WHITE);
        kepala.setFont(TEBAL);
        kepala.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        tabel.getTableHeader().setDefaultRenderer(kepala);
        return tabel;
    }

    public static JScrollPane gulir(Component isi) {
        JScrollPane gulir = new JScrollPane(isi);
        gulir.setBorder(BorderFactory.createLineBorder(GARIS));
        gulir.getViewport().setBackground(Color.WHITE);
        return gulir;
    }
}
