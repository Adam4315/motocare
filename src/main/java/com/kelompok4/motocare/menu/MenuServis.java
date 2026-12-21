// BAGIAN PRESENTASI 5: Isna Salsabila - file 1 dari 2
package com.kelompok4.motocare.menu;

import com.kelompok4.motocare.exception.ValidasiException;
import com.kelompok4.motocare.model.JenisServis;
import com.kelompok4.motocare.model.Kendaraan;
import com.kelompok4.motocare.model.Servis;
import com.kelompok4.motocare.service.BengkelManager;
import com.kelompok4.motocare.service.KalkulatorBiaya;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Submenu untuk mengelola jenis servis dan mencatat servis baru
 * beserta perhitungan biayanya.
 */
public class MenuServis extends MenuDasar {

    public MenuServis(Scanner input, BengkelManager manager) {
        super(input, manager);
    }

    @Override
    public void tampilkan() {
        while (true) {
            judul("SERVIS");
            System.out.println("1. Lihat jenis servis");
            System.out.println("2. Tambah jenis servis");
            System.out.println("3. Catat servis baru");
            System.out.println("0. Kembali");
            switch (bacaAngka("Pilih menu")) {
                case 1:
                    tampilkanJenisServis();
                    break;
                case 2:
                    tambahJenisServis();
                    break;
                case 3:
                    catatServis();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
    }

    private void tampilkanJenisServis() {
        int nomor = 1;
        for (JenisServis jenis : manager.getDaftarJenisServis()) {
            System.out.printf("%2d. %-20s %s%n", nomor, jenis.getNama(), KalkulatorBiaya.rupiah(jenis.getTarif()));
            nomor++;
        }
    }

    private void tambahJenisServis() {
        String nama = bacaTeks("Nama jenis servis");
        int tarif = bacaAngka("Tarif jasa (contoh 50000)");
        try {
            manager.tambahJenisServis(nama, tarif);
            System.out.println("Jenis servis " + nama + " tersimpan.");
        } catch (ValidasiException e) {
            System.out.println("Gagal: " + e.getMessage());
        }
    }

    private void catatServis() {
        Kendaraan kendaraan = manager.cariKendaraan(bacaTeks("No. polisi kendaraan"));
        if (kendaraan == null) {
            System.out.println("Kendaraan belum terdaftar. Daftarkan dulu di menu Data Kendaraan.");
            return;
        }
        System.out.println("Kendaraan: " + kendaraan + ", pemilik " + kendaraan.getPemilik());
        int kilometer = bacaAngka("Kilometer saat ini");
        String keluhan = bacaTeks("Keluhan pelanggan");

        tampilkanJenisServis();
        List<JenisServis> dipilih = new ArrayList<>();
        while (true) {
            int nomor = bacaAngka("Nomor jenis servis (0 = selesai memilih)");
            if (nomor == 0) {
                break;
            }
            try {
                dipilih.add(manager.getJenisServis(nomor));
            } catch (ValidasiException e) {
                System.out.println("  " + e.getMessage());
            }
        }

        try {
            Servis servis = manager.buatServis(kendaraan.getNoPolisi(), kilometer, keluhan, dipilih);
            cetakNota(servis);
            if (bacaYaTidak("Simpan servis ini?")) {
                manager.simpanServis(servis);
                System.out.println("Servis " + servis.getNoServis() + " tersimpan.");
            } else {
                System.out.println("Servis dibatalkan.");
            }
        } catch (ValidasiException e) {
            System.out.println("Gagal: " + e.getMessage());
        }
    }

    private void cetakNota(Servis servis) {
        Kendaraan kendaraan = servis.getKendaraan();
        System.out.println("----------------------------------------------");
        System.out.println("            NOTA SERVIS MOTOCARE");
        System.out.println("----------------------------------------------");
        System.out.println("No. Servis : " + servis.getNoServis());
        System.out.println("Tanggal    : " + servis.getTanggal());
        System.out.println("Kendaraan  : " + kendaraan);
        System.out.println("Pemilik    : " + kendaraan.getPemilik());
        System.out.println("Kilometer  : " + servis.getKilometer() + " km");
        System.out.println("Keluhan    : " + servis.getKeluhan());
        System.out.println("----------------------------------------------");
        for (JenisServis jenis : servis.getDaftarJenis()) {
            System.out.printf("%-26s %18s%n", jenis.getNama(), KalkulatorBiaya.rupiah(jenis.getTarif()));
        }
        System.out.println("Faktor jasa motor " + kendaraan.getJenis() + " : x" + kendaraan.getFaktorJasa());
        System.out.println("----------------------------------------------");
        System.out.printf("%-26s %18s%n", "Biaya jasa", KalkulatorBiaya.rupiah(servis.getBiayaJasa()));
        System.out.printf("%-26s %18s%n", "Diskon member", "- " + KalkulatorBiaya.rupiah(servis.getDiskon()));
        System.out.printf("%-26s %18s%n", "PPN 11%", KalkulatorBiaya.rupiah(servis.getPajak()));
        System.out.printf("%-26s %18s%n", "TOTAL BAYAR", KalkulatorBiaya.rupiah(servis.getTotal()));
        System.out.println("----------------------------------------------");
    }
}
