// BAGIAN PRESENTASI 4: Imam Malik Arriffa - file 3 dari 4
package com.kelompok4.motocare.menu;

import com.kelompok4.motocare.exception.ValidasiException;
import com.kelompok4.motocare.model.Kendaraan;
import com.kelompok4.motocare.model.Pelanggan;
import com.kelompok4.motocare.service.BengkelManager;
import java.util.Scanner;

/**
 * Submenu untuk mendaftarkan pelanggan dan melihat motor milik tiap pelanggan.
 */
public class MenuPelanggan extends MenuDasar {

    public MenuPelanggan(Scanner input, BengkelManager manager) {
        super(input, manager);
    }

    @Override
    public void tampilkan() {
        while (true) {
            judul("DATA PELANGGAN");
            System.out.println("1. Tambah pelanggan");
            System.out.println("2. Lihat daftar pelanggan");
            System.out.println("3. Lihat motor milik pelanggan");
            System.out.println("0. Kembali");
            switch (bacaAngka("Pilih menu")) {
                case 1:
                    tambahPelanggan();
                    break;
                case 2:
                    tampilkanDaftar();
                    break;
                case 3:
                    tampilkanMotorPelanggan();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
    }

    private void tambahPelanggan() {
        String nama = bacaTeks("Nama pelanggan");
        String telepon = bacaTeks("No. telepon (contoh 081234567890)");
        boolean member = bacaYaTidak("Daftar sebagai member?");
        try {
            Pelanggan baru = manager.tambahPelanggan(nama, telepon, member);
            System.out.println("Pelanggan tersimpan dengan ID " + baru.getId() + ".");
        } catch (ValidasiException e) {
            System.out.println("Gagal: " + e.getMessage());
        }
    }

    private void tampilkanDaftar() {
        System.out.printf("%-8s %-20s %-14s %-8s %s%n", "ID", "Nama", "Telepon", "Status", "Jumlah Motor");
        for (Pelanggan p : manager.getDaftarPelanggan()) {
            System.out.printf("%-8s %-20s %-14s %-8s %d%n", p.getId(), p.getNama(), p.getNoTelepon(),
                    p.isMember() ? "Member" : "Reguler", p.getDaftarKendaraan().size());
        }
    }

    private void tampilkanMotorPelanggan() {
        Pelanggan pelanggan = manager.cariPelanggan(bacaTeks("ID pelanggan (contoh PLG-001)"));
        if (pelanggan == null) {
            System.out.println("Pelanggan tidak ditemukan.");
            return;
        }
        System.out.println("Motor milik " + pelanggan.getNama() + " ("
                + pelanggan.getDaftarKendaraan().size() + " dari maksimal " + Pelanggan.MAKS_KENDARAAN + "):");
        int nomor = 1;
        for (Kendaraan k : pelanggan.getDaftarKendaraan()) {
            System.out.println("  " + nomor + ". " + k);
            nomor++;
        }
    }
}
