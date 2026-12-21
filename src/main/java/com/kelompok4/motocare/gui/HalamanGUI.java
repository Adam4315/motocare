// TAMPILAN GUI - dipakai untuk demo aplikasi, logika tetap di package service dan model
package com.kelompok4.motocare.gui;

import com.kelompok4.motocare.service.BengkelManager;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * Kelas abstrak induk semua halaman GUI (versi jendela dari MenuDasar).
 * Menyediakan judul halaman dan method bantu untuk menampilkan pesan.
 */
public abstract class HalamanGUI extends JPanel {

    protected final BengkelManager manager;

    protected HalamanGUI(BengkelManager manager, String judul, String keterangan) {
        super(new BorderLayout(0, 18));
        this.manager = manager;
        setBackground(Gaya.LATAR);
        setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        JLabel lblJudul = new JLabel(judul);
        lblJudul.setFont(Gaya.JUDUL);
        lblJudul.setForeground(Gaya.NAVY);
        JLabel lblKeterangan = new JLabel(keterangan);
        lblKeterangan.setFont(Gaya.NORMAL);
        lblKeterangan.setForeground(Gaya.ABU);
        JPanel kepala = new JPanel(new GridLayout(2, 1, 0, 2));
        kepala.setOpaque(false);
        kepala.add(lblJudul);
        kepala.add(lblKeterangan);
        add(kepala, BorderLayout.NORTH);
    }

    public abstract void muatUlang();

    protected void pesanInfo(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Berhasil", JOptionPane.INFORMATION_MESSAGE);
    }

    protected void pesanError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Data belum benar", JOptionPane.ERROR_MESSAGE);
    }
}
