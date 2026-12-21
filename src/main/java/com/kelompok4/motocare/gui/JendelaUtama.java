// TAMPILAN GUI - dipakai untuk demo aplikasi, logika tetap di package service dan model
package com.kelompok4.motocare.gui;

import com.kelompok4.motocare.service.BengkelManager;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Jendela utama: menu samping (sidebar) di kiri dan halaman di kanan.
 * Halaman ditukar memakai CardLayout tanpa membuka jendela baru.
 */
public class JendelaUtama extends JFrame {

    private final CardLayout tumpukan = new CardLayout();
    private final JPanel konten = new JPanel(tumpukan);
    private final Map<String, HalamanGUI> halaman = new LinkedHashMap<>();
    private final Map<String, JButton> menu = new LinkedHashMap<>();

    public JendelaUtama(BengkelManager manager) {
        super("MotoCare - Sistem Manajemen Servis Bengkel");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 760);
        setMinimumSize(new Dimension(1100, 640));
        setLocationRelativeTo(null);
        Dimension layar = Toolkit.getDefaultToolkit().getScreenSize();
        if (layar.width < 1400 || layar.height < 860) {
            setExtendedState(JFrame.MAXIMIZED_BOTH);
        }

        daftarkan("Pelanggan", new PanelPelanggan(manager));
        daftarkan("Kendaraan", new PanelKendaraan(manager));
        daftarkan("Servis Baru", new PanelServis(manager));
        daftarkan("Riwayat Servis", new PanelRiwayat(manager));

        JPanel akar = new JPanel(new BorderLayout());
        akar.add(buatSidebar(), BorderLayout.WEST);
        akar.add(konten, BorderLayout.CENTER);
        setContentPane(akar);
        tampilkan("Pelanggan");
    }

    private void daftarkan(String nama, HalamanGUI panel) {
        halaman.put(nama, panel);
        konten.add(panel, nama);
    }

    private JPanel buatSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(Gaya.NAVY);
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(28, 0, 20, 0));

        sidebar.add(teksSidebar("MotoCare", new Font("Segoe UI", Font.BOLD, 30), Gaya.ORANYE));
        sidebar.add(teksSidebar("Servis Bengkel Motor", Gaya.NORMAL, new Color(0xCBD5E1)));
        sidebar.add(Box.createVerticalStrut(36));
        for (String nama : halaman.keySet()) {
            JButton tombol = Gaya.tombol(nama, Gaya.NAVY);
            tombol.setHorizontalAlignment(JButton.LEFT);
            tombol.setBorder(BorderFactory.createEmptyBorder(13, 26, 13, 26));
            tombol.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
            tombol.setAlignmentX(Component.LEFT_ALIGNMENT);
            tombol.addActionListener(e -> tampilkan(nama));
            menu.put(nama, tombol);
            sidebar.add(tombol);
            sidebar.add(Box.createVerticalStrut(4));
        }
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(teksSidebar("Kelompok 4 - PBO", new Font("Segoe UI", Font.PLAIN, 12), Gaya.ABU));
        return sidebar;
    }

    private JLabel teksSidebar(String teks, Font huruf, Color warna) {
        JLabel label = new JLabel(teks);
        label.setFont(huruf);
        label.setForeground(warna);
        label.setBorder(BorderFactory.createEmptyBorder(2, 26, 2, 0));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private void tampilkan(String nama) {
        for (Map.Entry<String, JButton> entri : menu.entrySet()) {
            entri.getValue().setBackground(entri.getKey().equals(nama) ? Gaya.ORANYE : Gaya.NAVY);
        }
        halaman.get(nama).muatUlang();
        tumpukan.show(konten, nama);
    }
}
