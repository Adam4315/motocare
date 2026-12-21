// TAMPILAN GUI - dipakai untuk demo aplikasi, logika tetap di package service dan model
package com.kelompok4.motocare.gui;

import com.kelompok4.motocare.exception.ValidasiException;
import com.kelompok4.motocare.model.JenisServis;
import com.kelompok4.motocare.model.Kendaraan;
import com.kelompok4.motocare.model.Servis;
import com.kelompok4.motocare.service.BengkelManager;
import com.kelompok4.motocare.service.KalkulatorBiaya;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

/**
 * Halaman catat servis: pilih motor dan jenis servis, hitung biaya
 * (tampil sebagai nota), lalu simpan.
 */
public class PanelServis extends HalamanGUI {

    private final JComboBox<Kendaraan> cbKendaraan = new JComboBox<>();
    private final JLabel lblPemilik = new JLabel(" ");
    private final JSpinner spKilometer = new JSpinner(new SpinnerNumberModel(1000, 0, 999999, 100));
    private final JTextField txtKeluhan = Gaya.field();
    private final JPanel panelCentang = new JPanel(new GridLayout(0, 1, 0, 6));
    private final Map<JCheckBox, JenisServis> pilihan = new LinkedHashMap<>();
    private final JTextArea txtNota = new JTextArea();

    public PanelServis(BengkelManager manager) {
        super(manager, "Servis Baru", "Pilih motor dan jenis servis, biaya dihitung otomatis lalu tampil di nota");
        lblPemilik.setFont(Gaya.NORMAL);
        lblPemilik.setForeground(Gaya.ABU);
        cbKendaraan.addActionListener(e -> tampilkanPemilik());
        JPanel dataServis = Gaya.kartu("Data Servis", Gaya.formulir(
                Gaya.label("Kendaraan"), cbKendaraan, lblPemilik,
                Gaya.label("Kilometer saat ini"), spKilometer,
                Gaya.label("Keluhan pelanggan"), txtKeluhan));

        panelCentang.setBackground(Color.WHITE);
        JPanel rapat = new JPanel(new BorderLayout());
        rapat.setBackground(Color.WHITE);
        rapat.add(panelCentang, BorderLayout.NORTH);
        JButton btnJenisBaru = Gaya.tombol("+ Jenis Servis Baru", Gaya.NAVY);
        btnJenisBaru.addActionListener(e -> tambahJenisServis());
        JPanel jenisIsi = new JPanel(new BorderLayout(0, 12));
        jenisIsi.setOpaque(false);
        jenisIsi.add(Gaya.gulir(rapat), BorderLayout.CENTER);
        jenisIsi.add(btnJenisBaru, BorderLayout.SOUTH);

        JPanel kiri = new JPanel(new BorderLayout(0, 16));
        kiri.setOpaque(false);
        kiri.add(dataServis, BorderLayout.NORTH);
        kiri.add(Gaya.kartu("Jenis Servis (centang yang dikerjakan)", jenisIsi), BorderLayout.CENTER);
        kiri.setPreferredSize(new Dimension(470, 0));

        txtNota.setEditable(false);
        txtNota.setFont(Gaya.MONO);
        txtNota.setText("Klik \"Hitung Biaya\" untuk melihat nota.");
        JButton btnHitung = Gaya.tombol("Hitung Biaya", Gaya.NAVY);
        JButton btnSimpan = Gaya.tombol("Simpan Servis", Gaya.ORANYE);
        btnHitung.addActionListener(e -> hitung());
        btnSimpan.addActionListener(e -> simpan());
        JPanel barTombol = new JPanel(new GridLayout(1, 2, 10, 0));
        barTombol.setOpaque(false);
        barTombol.add(btnHitung);
        barTombol.add(btnSimpan);
        JPanel kananIsi = new JPanel(new BorderLayout(0, 12));
        kananIsi.setOpaque(false);
        kananIsi.add(Gaya.gulir(txtNota), BorderLayout.CENTER);
        kananIsi.add(barTombol, BorderLayout.SOUTH);
        JPanel isi = new JPanel(new BorderLayout(18, 0));
        isi.setOpaque(false);
        isi.add(kiri, BorderLayout.WEST);
        isi.add(Gaya.kartu("Nota", kananIsi), BorderLayout.CENTER);
        add(isi, BorderLayout.CENTER);
    }

    private void tampilkanPemilik() {
        Kendaraan k = (Kendaraan) cbKendaraan.getSelectedItem();
        if (k == null) {
            lblPemilik.setText(" ");
            return;
        }
        lblPemilik.setText("<html>Pemilik: " + k.getPemilik() + "<br>Faktor jasa x" + k.getFaktorJasa() + "</html>");
        int kmTerakhir = 0;
        for (Servis lama : manager.getRiwayat(k.getNoPolisi())) {
            kmTerakhir = Math.max(kmTerakhir, lama.getKilometer());
        }
        spKilometer.setValue(kmTerakhir > 0 ? kmTerakhir : 1000);
    }

    private Servis buatServisDariForm() throws ValidasiException {
        Kendaraan kendaraan = (Kendaraan) cbKendaraan.getSelectedItem();
        if (kendaraan == null) {
            throw new ValidasiException("Pilih kendaraan dulu.");
        }
        List<JenisServis> dipilih = new ArrayList<>();
        for (Map.Entry<JCheckBox, JenisServis> entri : pilihan.entrySet()) {
            if (entri.getKey().isSelected()) {
                dipilih.add(entri.getValue());
            }
        }
        return manager.buatServis(kendaraan.getNoPolisi(), (Integer) spKilometer.getValue(),
                txtKeluhan.getText().trim(), dipilih);
    }

    private void hitung() {
        try {
            txtNota.setText(buatNota(buatServisDariForm()));
        } catch (ValidasiException ex) {
            pesanError(ex.getMessage());
        }
    }

    private void simpan() {
        try {
            Servis servis = buatServisDariForm();
            manager.simpanServis(servis);
            txtNota.setText(buatNota(servis) + "\n          *** TERSIMPAN ***");
            pesanInfo("Servis " + servis.getNoServis() + " tersimpan.");
            txtKeluhan.setText("");
            for (JCheckBox centang : pilihan.keySet()) {
                centang.setSelected(false);
            }
        } catch (ValidasiException ex) {
            pesanError(ex.getMessage());
        }
    }

    private void tambahJenisServis() {
        String nama = JOptionPane.showInputDialog(this, "Nama jenis servis baru:");
        if (nama == null) {
            return;
        }
        String tarif = JOptionPane.showInputDialog(this, "Tarif jasa (contoh 50000):");
        if (tarif == null) {
            return;
        }
        try {
            manager.tambahJenisServis(nama.trim(), Integer.parseInt(tarif.trim()));
            muatUlang();
        } catch (NumberFormatException ex) {
            pesanError("Tarif harus berupa angka bulat, contoh 50000.");
        } catch (ValidasiException ex) {
            pesanError(ex.getMessage());
        }
    }

    private String buatNota(Servis servis) {
        Kendaraan k = servis.getKendaraan();
        StringBuilder nota = new StringBuilder();
        nota.append("        NOTA SERVIS MOTOCARE\n");
        nota.append("----------------------------------------\n");
        nota.append("No. Servis : ").append(servis.getNoServis()).append("\n");
        nota.append("Tanggal    : ").append(servis.getTanggal()).append("\n");
        nota.append("Kendaraan  : ").append(k.getNoPolisi()).append("\n");
        nota.append("             ").append(k.getMerek()).append(" (").append(k.getJenis()).append(")\n");
        nota.append("Pemilik    : ").append(k.getPemilik().getNama())
                .append(k.getPemilik().isMember() ? " [Member]" : "").append("\n");
        nota.append("Kilometer  : ").append(servis.getKilometer()).append(" km\n");
        nota.append("----------------------------------------\n");
        for (JenisServis jenis : servis.getDaftarJenis()) {
            nota.append(baris(jenis.getNama(), KalkulatorBiaya.rupiah(jenis.getTarif())));
        }
        nota.append(baris("Faktor jasa " + k.getJenis(), "x" + k.getFaktorJasa()));
        nota.append("----------------------------------------\n");
        nota.append(baris("Biaya jasa", KalkulatorBiaya.rupiah(servis.getBiayaJasa())));
        nota.append(baris("Diskon member", "- " + KalkulatorBiaya.rupiah(servis.getDiskon())));
        nota.append(baris("PPN 11%", KalkulatorBiaya.rupiah(servis.getPajak())));
        nota.append("----------------------------------------\n");
        nota.append(baris("TOTAL BAYAR", KalkulatorBiaya.rupiah(servis.getTotal())));
        return nota.toString();
    }

    private static String baris(String kiri, String kanan) {
        return String.format("%-22s %17s%n", kiri, kanan);
    }

    @Override
    public void muatUlang() {
        Object dipilih = cbKendaraan.getSelectedItem();
        cbKendaraan.removeAllItems();
        for (Kendaraan k : manager.getDaftarKendaraan()) {
            cbKendaraan.addItem(k);
        }
        if (dipilih != null) {
            cbKendaraan.setSelectedItem(dipilih);
        }
        List<JenisServis> sudahDicentang = new ArrayList<>();
        for (Map.Entry<JCheckBox, JenisServis> entri : pilihan.entrySet()) {
            if (entri.getKey().isSelected()) {
                sudahDicentang.add(entri.getValue());
            }
        }
        pilihan.clear();
        panelCentang.removeAll();
        for (JenisServis jenis : manager.getDaftarJenisServis()) {
            JCheckBox centang = new JCheckBox(jenis.getNama() + "  -  " + KalkulatorBiaya.rupiah(jenis.getTarif()));
            centang.setFont(Gaya.NORMAL);
            centang.setBackground(Color.WHITE);
            centang.setSelected(sudahDicentang.contains(jenis));
            pilihan.put(centang, jenis);
            panelCentang.add(centang);
        }
        panelCentang.revalidate();
        panelCentang.repaint();
        tampilkanPemilik();
    }
}
