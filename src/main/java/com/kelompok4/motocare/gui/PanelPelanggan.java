// TAMPILAN GUI - dipakai untuk demo aplikasi, logika tetap di package service dan model
package com.kelompok4.motocare.gui;

import com.kelompok4.motocare.exception.ValidasiException;
import com.kelompok4.motocare.model.Kendaraan;
import com.kelompok4.motocare.model.Pelanggan;
import com.kelompok4.motocare.service.BengkelManager;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 * Halaman data pelanggan: form pelanggan baru, tabel pelanggan, dan daftar
 * motor milik pelanggan yang dipilih (satu pelanggan maksimal 5 motor).
 */
public class PanelPelanggan extends HalamanGUI {

    private final JTextField txtNama = Gaya.field();
    private final JTextField txtTelepon = Gaya.field();
    private final JCheckBox chkMember = new JCheckBox("Member (diskon jasa 10%)");
    private final DefaultTableModel model = Gaya.modelTabel("ID", "Nama", "Telepon", "Status", "Jumlah Motor");
    private final JTable tabel = Gaya.tabel(model);
    private final JTextArea txtMotor = new JTextArea(6, 20);

    public PanelPelanggan(BengkelManager manager) {
        super(manager, "Data Pelanggan", "Daftarkan pelanggan dulu, lalu motornya di halaman Kendaraan");
        chkMember.setOpaque(false);
        JButton btnSimpan = Gaya.tombol("Simpan Pelanggan", Gaya.ORANYE);
        btnSimpan.addActionListener(e -> simpan());
        JPanel form = Gaya.kartu("Pelanggan Baru", Gaya.formulir(
                Gaya.label("Nama lengkap"), txtNama,
                Gaya.label("No. telepon (contoh 081234567890)"), txtTelepon,
                chkMember, btnSimpan));
        form.setPreferredSize(new Dimension(330, 0));

        txtMotor.setEditable(false);
        txtMotor.setFont(Gaya.MONO);
        tabel.getSelectionModel().addListSelectionListener(e -> tampilkanMotor());
        JScrollPane gulirMotor = Gaya.gulir(txtMotor);
        gulirMotor.setPreferredSize(new Dimension(0, 190));

        JPanel kanan = new JPanel(new BorderLayout(0, 16));
        kanan.setOpaque(false);
        kanan.add(Gaya.kartu("Daftar Pelanggan", Gaya.gulir(tabel)), BorderLayout.CENTER);
        kanan.add(Gaya.kartu("Motor Milik Pelanggan Terpilih", gulirMotor), BorderLayout.SOUTH);

        JPanel isi = new JPanel(new BorderLayout(18, 0));
        isi.setOpaque(false);
        isi.add(form, BorderLayout.WEST);
        isi.add(kanan, BorderLayout.CENTER);
        add(isi, BorderLayout.CENTER);
    }

    private void simpan() {
        try {
            Pelanggan baru = manager.tambahPelanggan(txtNama.getText().trim(), txtTelepon.getText().trim(),
                    chkMember.isSelected());
            pesanInfo("Pelanggan " + baru.getNama() + " tersimpan dengan ID " + baru.getId() + ".");
            txtNama.setText("");
            txtTelepon.setText("");
            chkMember.setSelected(false);
            muatUlang();
        } catch (ValidasiException ex) {
            pesanError(ex.getMessage());
        }
    }

    private void tampilkanMotor() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            txtMotor.setText("Klik salah satu pelanggan di tabel untuk melihat motornya.");
            return;
        }
        Pelanggan pelanggan = manager.getDaftarPelanggan().get(baris);
        List<Kendaraan> motor = pelanggan.getDaftarKendaraan();
        StringBuilder teks = new StringBuilder(pelanggan.getNama() + " punya " + motor.size()
                + " dari maksimal " + Pelanggan.MAKS_KENDARAAN + " motor:\n");
        for (int i = 0; i < motor.size(); i++) {
            teks.append("  ").append(i + 1).append(". ").append(motor.get(i)).append("\n");
        }
        txtMotor.setText(teks.toString());
    }

    @Override
    public void muatUlang() {
        model.setRowCount(0);
        for (Pelanggan p : manager.getDaftarPelanggan()) {
            model.addRow(new Object[]{p.getId(), p.getNama(), p.getNoTelepon(),
                p.isMember() ? "Member" : "Reguler", p.getDaftarKendaraan().size() + " motor"});
        }
        tampilkanMotor();
    }
}
