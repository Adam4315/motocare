// BAGIAN PRESENTASI 1: Adam Bravia Suksma - file 1 dari 6
package com.kelompok4.motocare;

import com.kelompok4.motocare.menu.MenuUtama;
import com.kelompok4.motocare.service.BengkelManager;
import com.kelompok4.motocare.service.KalkulatorBiaya;
import java.util.Scanner;

/**
 * Titik awal program MotoCare - Sistem Manajemen Servis Bengkel.
 * Kelompok 4, mata kuliah Pemrograman Berorientasi Objek.
 */
public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BengkelManager manager = new BengkelManager(new KalkulatorBiaya());
        manager.isiDataContoh();
        MenuUtama menu = new MenuUtama(input, manager);
        menu.tampilkan();
        input.close();
    }
}
