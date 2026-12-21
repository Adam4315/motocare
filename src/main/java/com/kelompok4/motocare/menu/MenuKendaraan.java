// BAGIAN PRESENTASI 4: Imam Malik Arriffa - file 4 dari 4
package com.kelompok4.motocare.menu;

import com.kelompok4.motocare.exception.ValidasiException;
import com.kelompok4.motocare.model.Kendaraan;
import com.kelompok4.motocare.model.Pelanggan;
import com.kelompok4.motocare.service.BengkelManager;
import java.util.Scanner;

/**
 * Submenu untuk mendaftarkan kendaraan ke pelanggan yang sudah ada
 * dan melihat semua kendaraan yang terdaftar.
 */
public class MenuKendaraan extends MenuDasar {

    public MenuKendaraan(Scanner input, BengkelManager manager) {
        super(input, manager);
    }

    @Override
    public void tampilkan() {
        while (true) {
            judul("DATA KENDARAAN");
            System.out.println("1. Tambah kendaraan");
            System.out.println("2. Lihat daftar kendaraan");
            System.out.println("0. Kembali");
            switch (bacaAngka("Pilih menu")) {
                case 1:
                    tambahKendaraan();
                    break;
                case 2:
                    tampilkanDaftar();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
    }

    private void tambahKendaraan() {
        System.out.println("Pelanggan terdaftar:");
        for (Pelanggan p : manager.getDaftarPelanggan()) {
            System.out.println("  " + p);
        }
        String idPemilik = bacaTeks("ID pemilik");
        int jenis = bacaAngka("Jenis motor (1 = Matic, 2 = Bebek, 3 = Sport)");
        String noPolisi = bacaTeks("No. polisi (contoh B 1234 ABC)");
        String merek = bacaTeks("Merek dan tipe (contoh Honda Vario)");
        int cc = bacaAngka("Kapasitas mesin (cc)");
        try {
            Kendaraan baru = manager.tambahKendaraan(jenis, noPolisi, merek, cc, idPemilik);
            System.out.println("Kendaraan " + baru + " terdaftar atas nama " + baru.getPemilik().getNama() + ".");
        } catch (ValidasiException e) {
            System.out.println("Gagal: " + e.getMessage());
        }
    }

    private void tampilkanDaftar() {
        System.out.printf("%-12s %-6s %-16s %-6s %s%n", "No. Polisi", "Jenis", "Merek", "CC", "Pemilik");
        for (Kendaraan k : manager.getDaftarKendaraan()) {
            System.out.printf("%-12s %-6s %-16s %-6d %s%n", k.getNoPolisi(), k.getJenis(), k.getMerek(),
                    k.getKapasitasMesin(), k.getPemilik());
        }
    }
}
