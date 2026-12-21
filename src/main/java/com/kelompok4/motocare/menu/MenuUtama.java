// BAGIAN PRESENTASI 4: Imam Malik Arriffa - file 2 dari 4
package com.kelompok4.motocare.menu;

import com.kelompok4.motocare.service.BengkelManager;
import java.util.Scanner;

/**
 * Menu paling atas. Pilihan pengguna diteruskan ke submenu yang sesuai.
 */
public class MenuUtama extends MenuDasar {

    private final MenuDasar[] daftarSubmenu;

    public MenuUtama(Scanner input, BengkelManager manager) {
        super(input, manager);
        daftarSubmenu = new MenuDasar[]{
            new MenuPelanggan(input, manager),
            new MenuKendaraan(input, manager),
            new MenuServis(input, manager),
            new MenuRiwayat(input, manager)
        };
    }

    @Override
    public void tampilkan() {
        System.out.println("Selamat datang di MotoCare - Sistem Manajemen Servis Bengkel");
        while (true) {
            judul("MENU UTAMA");
            System.out.println("1. Data Pelanggan");
            System.out.println("2. Data Kendaraan");
            System.out.println("3. Servis (jenis servis & catat servis)");
            System.out.println("4. Riwayat Servis");
            System.out.println("0. Keluar");
            int pilihan = bacaAngka("Pilih menu");
            if (pilihan == 0) {
                System.out.println("Terima kasih telah memakai MotoCare.");
                return;
            }
            if (pilihan >= 1 && pilihan <= daftarSubmenu.length) {
                daftarSubmenu[pilihan - 1].tampilkan();
            } else {
                System.out.println("Pilihan tidak tersedia.");
            }
        }
    }
}
