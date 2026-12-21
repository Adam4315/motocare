// TAMPILAN GUI - dipakai untuk demo aplikasi, logika tetap di package service dan model
package com.kelompok4.motocare.gui;

import com.kelompok4.motocare.exception.ValidasiException;
import com.kelompok4.motocare.model.Kendaraan;
import com.kelompok4.motocare.model.Pelanggan;
import com.kelompok4.motocare.service.BengkelManager;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

/**
 * Halaman data kendaraan: mendaftarkan motor ke pelanggan yang sudah ada
 * dan menampilkan semua motor beserta faktor jasanya.
 */
public class PanelKendaraan extends HalamanGUI {

    private final JComboBox<Pelanggan> cbPemilik = new JComboBox<>();
    private final JComboBox<String> cbJenis = new JComboBox<>(new String[]{"Matic", "Bebek", "Sport"});
    private final JTextField txtNoPolisi = Gaya.field();
    private final JTextField txtMerek = Gaya.field();
    private final JSpinner spCc = new JSpinner(new SpinnerNumberModel(125, 50, 2000, 5));
    private final DefaultTableModel model = Gaya.modelTabel(
            "No. Polisi", "Jenis", "Merek", "CC", "Faktor Jasa", "Pemilik");

    public PanelKendaraan(BengkelManager manager) {
        super(manager, "Data Kendaraan", "Motor didaftarkan ke ID pelanggan; satu pelanggan maksimal 5 motor");
        JButton btnSimpan = Gaya.tombol("Simpan Kendaraan", Gaya.ORANYE);
        btnSimpan.addActionListener(e -> simpan());
        JPanel form = Gaya.kartu("Kendaraan Baru", Gaya.formulir(
                Gaya.label("Pemilik"), cbPemilik,
                Gaya.label("Jenis motor"), cbJenis,
                Gaya.label("No. polisi (contoh B 1234 ABC)"), txtNoPolisi,
                Gaya.label("Merek dan tipe"), txtMerek,
                Gaya.label("Kapasitas mesin (cc)"), spCc,
                btnSimpan));
        form.setPreferredSize(new Dimension(330, 0));

        JPanel isi = new JPanel(new BorderLayout(18, 0));
        isi.setOpaque(false);
        isi.add(form, BorderLayout.WEST);
        isi.add(Gaya.kartu("Daftar Kendaraan", Gaya.gulir(Gaya.tabel(model))), BorderLayout.CENTER);
        add(isi, BorderLayout.CENTER);
    }

    private void simpan() {
        Pelanggan pemilik = (Pelanggan) cbPemilik.getSelectedItem();
        try {
            Kendaraan baru = manager.tambahKendaraan(cbJenis.getSelectedIndex() + 1, txtNoPolisi.getText().trim(),
                    txtMerek.getText().trim(), (Integer) spCc.getValue(), pemilik == null ? "" : pemilik.getId());
            pesanInfo("Kendaraan " + baru.getNoPolisi() + " terdaftar atas nama " + baru.getPemilik().getNama() + ".");
            txtNoPolisi.setText("");
            txtMerek.setText("");
            muatUlang();
        } catch (ValidasiException ex) {
            pesanError(ex.getMessage());
        }
    }

    @Override
    public void muatUlang() {
        Object dipilih = cbPemilik.getSelectedItem();
        cbPemilik.removeAllItems();
        for (Pelanggan p : manager.getDaftarPelanggan()) {
            cbPemilik.addItem(p);
        }
        if (dipilih != null) {
            cbPemilik.setSelectedItem(dipilih);
        }
        model.setRowCount(0);
        for (Kendaraan k : manager.getDaftarKendaraan()) {
            model.addRow(new Object[]{k.getNoPolisi(), k.getJenis(), k.getMerek(), k.getKapasitasMesin() + " cc",
                "x" + k.getFaktorJasa(), k.getPemilik().getNama()});
        }
    }
}
