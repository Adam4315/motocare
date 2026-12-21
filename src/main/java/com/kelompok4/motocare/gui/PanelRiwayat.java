// TAMPILAN GUI - dipakai untuk demo aplikasi, logika tetap di package service dan model
package com.kelompok4.motocare.gui;

import com.kelompok4.motocare.model.Pelanggan;
import com.kelompok4.motocare.model.Servis;
import com.kelompok4.motocare.service.BengkelManager;
import com.kelompok4.motocare.service.KalkulatorBiaya;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 * Halaman riwayat servis: semua servis, per nomor polisi, atau per ID
 * pelanggan (semua motor miliknya), lengkap dengan total biaya.
 */
public class PanelRiwayat extends HalamanGUI {

    private final JTextField txtCari = Gaya.field();
    private final DefaultTableModel model = Gaya.modelTabel(
            "No. Servis", "Tanggal", "No. Polisi", "Pemilik", "KM", "Jenis Servis", "Total");
    private final JLabel lblRingkasan = new JLabel(" ");

    public PanelRiwayat(BengkelManager manager) {
        super(manager, "Riwayat Servis", "Kosongkan pencarian untuk semua servis, atau isi no. polisi / ID pelanggan");
        txtCari.setColumns(22);
        txtCari.addActionListener(e -> muatUlang());
        JButton btnCari = Gaya.tombol("Cari", Gaya.ORANYE);
        JButton btnSemua = Gaya.tombol("Tampilkan Semua", Gaya.NAVY);
        btnCari.addActionListener(e -> muatUlang());
        btnSemua.addActionListener(e -> {
            txtCari.setText("");
            muatUlang();
        });
        JPanel barCari = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        barCari.setOpaque(false);
        barCari.add(Gaya.label("Cari:"));
        barCari.add(txtCari);
        barCari.add(btnCari);
        barCari.add(btnSemua);

        lblRingkasan.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblRingkasan.setForeground(Gaya.ORANYE);
        JPanel isiKartu = new JPanel(new BorderLayout(0, 14));
        isiKartu.setOpaque(false);
        isiKartu.add(barCari, BorderLayout.NORTH);
        JTable tabel = Gaya.tabel(model);
        int[] lebar = {90, 100, 105, 130, 70, 300, 110};
        for (int i = 0; i < lebar.length; i++) {
            tabel.getColumnModel().getColumn(i).setPreferredWidth(lebar[i]);
        }
        isiKartu.add(Gaya.gulir(tabel), BorderLayout.CENTER);
        isiKartu.add(lblRingkasan, BorderLayout.SOUTH);
        add(Gaya.kartu("Daftar Servis", isiKartu), BorderLayout.CENTER);
    }

    private List<Servis> cariServis(String kata) {
        if (kata.isEmpty()) {
            return manager.getDaftarServis();
        }
        Pelanggan pelanggan = manager.cariPelanggan(kata);
        if (pelanggan == null) {
            return manager.getRiwayat(kata);        // versi 1: getRiwayat(String noPolisi)
        }
        return manager.getRiwayat(pelanggan);       // versi 2: getRiwayat(Pelanggan pelanggan)
    }

    @Override
    public void muatUlang() {
        List<Servis> daftar = cariServis(txtCari.getText().trim());
        model.setRowCount(0);
        double total = 0;
        for (Servis s : daftar) {
            model.addRow(new Object[]{s.getNoServis(), s.getTanggal(), s.getKendaraan().getNoPolisi(),
                s.getKendaraan().getPemilik().getNama(), s.getKilometer(), s.getRingkasanJenis(),
                KalkulatorBiaya.rupiah(s.getTotal())});
            total += s.getTotal();
        }
        lblRingkasan.setText(daftar.size() + " servis  |  Total biaya " + KalkulatorBiaya.rupiah(total));
    }
}
