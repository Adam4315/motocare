// BAGIAN PRESENTASI 5: Isna Salsabila - file 2 dari 2
package com.kelompok4.motocare.menu;

import com.kelompok4.motocare.model.Kendaraan;
import com.kelompok4.motocare.model.Pelanggan;
import com.kelompok4.motocare.model.Servis;
import com.kelompok4.motocare.service.BengkelManager;
import com.kelompok4.motocare.service.KalkulatorBiaya;
import java.util.List;
import java.util.Scanner;

/**
 * Submenu untuk menampilkan riwayat servis: per kendaraan, per pelanggan
 * (semua motornya), atau seluruh servis.
 */
public class MenuRiwayat extends MenuDasar {

    public MenuRiwayat(Scanner input, BengkelManager manager) {
        super(input, manager);
    }

    @Override
    public void tampilkan() {
        while (true) {
            judul("RIWAYAT SERVIS");
            System.out.println("1. Riwayat satu kendaraan");
            System.out.println("2. Riwayat semua motor milik pelanggan");
            System.out.println("3. Semua servis");
            System.out.println("0. Kembali");
            switch (bacaAngka("Pilih menu")) {
                case 1:
                    cetakTabel(manager.getRiwayat(bacaTeks("No. polisi")));
                    break;
                case 2:
                    riwayatPelanggan();
                    break;
                case 3:
                    cetakTabel(manager.getDaftarServis());
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
    }

    private void riwayatPelanggan() {
        Pelanggan pelanggan = manager.cariPelanggan(bacaTeks("ID pelanggan (contoh PLG-001)"));
        if (pelanggan == null) {
            System.out.println("Pelanggan tidak ditemukan.");
            return;
        }
        for (Kendaraan kendaraan : pelanggan.getDaftarKendaraan()) {
            System.out.println();
            System.out.println(">> " + kendaraan);
            cetakTabel(manager.getRiwayat(kendaraan.getNoPolisi()));
        }
    }

    private void cetakTabel(List<Servis> daftar) {
        if (daftar.isEmpty()) {
            System.out.println("Belum ada riwayat servis.");
            return;
        }
        double total = 0;
        System.out.printf("%-8s %-10s %-11s %-7s %-34s %s%n",
                "No.", "Tanggal", "No. Polisi", "KM", "Jenis Servis", "Total");
        for (Servis s : daftar) {
            System.out.printf("%-8s %-10s %-11s %-7d %-34s %s%n", s.getNoServis(), s.getTanggal(),
                    s.getKendaraan().getNoPolisi(), s.getKilometer(), s.getRingkasanJenis(),
                    KalkulatorBiaya.rupiah(s.getTotal()));
            total += s.getTotal();
        }
        System.out.println("Jumlah servis: " + daftar.size() + ", total biaya: " + KalkulatorBiaya.rupiah(total));
    }
}
