// TAMPILAN GUI - dipakai untuk demo aplikasi, logika tetap di package service dan model
package com.kelompok4.motocare.gui;

import com.kelompok4.motocare.service.BengkelManager;
import com.kelompok4.motocare.service.KalkulatorBiaya;
import javax.swing.SwingUtilities;

/**
 * Titik awal MotoCare versi jendela (GUI Swing). Memakai BengkelManager dan
 * data contoh yang sama dengan versi console (Main.java).
 */
public class MainGUI {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Gaya.terapkan();
            BengkelManager manager = new BengkelManager(new KalkulatorBiaya());
            manager.isiDataContoh();
            new JendelaUtama(manager).setVisible(true);
        });
    }
}
