// BAGIAN PRESENTASI 3: Muhammad Febrian Rohim - file 2 dari 2
package com.kelompok4.motocare.service;

import com.kelompok4.motocare.exception.ValidasiException;
import com.kelompok4.motocare.model.JenisServis;
import com.kelompok4.motocare.model.Kendaraan;
import com.kelompok4.motocare.model.MotorBebek;
import com.kelompok4.motocare.model.MotorMatic;
import com.kelompok4.motocare.model.MotorSport;
import com.kelompok4.motocare.model.Pelanggan;
import com.kelompok4.motocare.model.Servis;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Pusat logika bisnis MotoCare. Menu tidak pernah mengubah data secara
 * langsung, tetapi selalu lewat method di kelas ini supaya validasi berjalan.
 */
public class BengkelManager {

    private final PerhitunganBiaya kalkulator;
    private final List<Pelanggan> daftarPelanggan = new ArrayList<>();
    private final List<Kendaraan> daftarKendaraan = new ArrayList<>();
    private final List<JenisServis> daftarJenisServis = new ArrayList<>();
    private final List<Servis> daftarServis = new ArrayList<>();

    public BengkelManager(PerhitunganBiaya kalkulator) {
        this.kalkulator = kalkulator;
    }

    // ===================== PELANGGAN =====================

    public Pelanggan tambahPelanggan(String nama, String noTelepon, boolean member) throws ValidasiException {
        if (nama.isBlank()) {
            throw new ValidasiException("Nama pelanggan wajib diisi.");
        }
        if (!noTelepon.matches("08[0-9]{8,11}")) {
            throw new ValidasiException("Nomor telepon harus diawali 08 dan berisi 10-13 angka.");
        }
        String id = String.format("PLG-%03d", daftarPelanggan.size() + 1);
        Pelanggan pelanggan = new Pelanggan(id, nama, noTelepon, member);
        daftarPelanggan.add(pelanggan);
        return pelanggan;
    }

    public Pelanggan cariPelanggan(String id) {
        for (Pelanggan pelanggan : daftarPelanggan) {
            if (pelanggan.getId().equalsIgnoreCase(id)) {
                return pelanggan;
            }
        }
        return null;
    }

    public List<Pelanggan> getDaftarPelanggan() {
        return Collections.unmodifiableList(daftarPelanggan);
    }

    // ===================== KENDARAAN =====================

    public Kendaraan tambahKendaraan(int jenis, String noPolisi, String merek, int kapasitasMesin,
                                     String idPemilik) throws ValidasiException {
        Pelanggan pemilik = cariPelanggan(idPemilik);
        if (pemilik == null) {
            throw new ValidasiException("Pelanggan dengan ID " + idPemilik + " tidak ditemukan.");
        }
        if (noPolisi.isBlank() || merek.isBlank()) {
            throw new ValidasiException("Nomor polisi dan merek wajib diisi.");
        }
        if (cariKendaraan(noPolisi) != null) {
            throw new ValidasiException("Kendaraan " + noPolisi.toUpperCase() + " sudah terdaftar.");
        }
        if (kapasitasMesin < 50 || kapasitasMesin > 2000) {
            throw new ValidasiException("Kapasitas mesin harus antara 50 dan 2000 cc.");
        }
        String nopol = noPolisi.toUpperCase();
        Kendaraan kendaraan;
        if (jenis == 1) {
            kendaraan = new MotorMatic(nopol, merek, kapasitasMesin, pemilik);
        } else if (jenis == 2) {
            kendaraan = new MotorBebek(nopol, merek, kapasitasMesin, pemilik);
        } else if (jenis == 3) {
            kendaraan = new MotorSport(nopol, merek, kapasitasMesin, pemilik);
        } else {
            throw new ValidasiException("Jenis motor harus 1 (Matic), 2 (Bebek), atau 3 (Sport).");
        }
        pemilik.tambahKendaraan(kendaraan);
        daftarKendaraan.add(kendaraan);
        return kendaraan;
    }

    public Kendaraan cariKendaraan(String noPolisi) {
        for (Kendaraan kendaraan : daftarKendaraan) {
            if (kunci(kendaraan.getNoPolisi()).equals(kunci(noPolisi))) {
                return kendaraan;
            }
        }
        return null;
    }

    public List<Kendaraan> getDaftarKendaraan() {
        return Collections.unmodifiableList(daftarKendaraan);
    }

    // ===================== JENIS SERVIS =====================

    public JenisServis tambahJenisServis(String nama, double tarif) throws ValidasiException {
        if (nama.isBlank()) {
            throw new ValidasiException("Nama jenis servis wajib diisi.");
        }
        if (tarif <= 0) {
            throw new ValidasiException("Tarif jasa harus lebih dari 0.");
        }
        JenisServis jenis = new JenisServis(nama, tarif);
        daftarJenisServis.add(jenis);
        return jenis;
    }

    public JenisServis getJenisServis(int nomor) throws ValidasiException {
        if (nomor < 1 || nomor > daftarJenisServis.size()) {
            throw new ValidasiException("Nomor jenis servis " + nomor + " tidak ada di daftar.");
        }
        return daftarJenisServis.get(nomor - 1);
    }

    public List<JenisServis> getDaftarJenisServis() {
        return Collections.unmodifiableList(daftarJenisServis);
    }

    // ===================== TRANSAKSI SERVIS =====================

    public Servis buatServis(String noPolisi, int kilometer, String keluhan,
                             List<JenisServis> daftarJenis) throws ValidasiException {
        Kendaraan kendaraan = cariKendaraan(noPolisi);
        if (kendaraan == null) {
            throw new ValidasiException("Kendaraan " + noPolisi + " belum terdaftar.");
        }
        if (daftarJenis.isEmpty()) {
            throw new ValidasiException("Pilih minimal satu jenis servis.");
        }
        if (kilometer <= 0) {
            throw new ValidasiException("Kilometer harus lebih dari 0.");
        }
        for (Servis lama : getRiwayat(noPolisi)) {
            if (kilometer < lama.getKilometer()) {
                throw new ValidasiException("Kilometer tidak boleh lebih kecil dari servis sebelumnya ("
                        + lama.getKilometer() + " km).");
            }
        }
        String noServis = String.format("SRV-%03d", daftarServis.size() + 1);
        Servis servis = new Servis(noServis, kendaraan, LocalDate.now(), kilometer, keluhan);
        for (JenisServis jenis : daftarJenis) {
            servis.tambahJenis(jenis);
        }
        kalkulator.hitung(servis);
        return servis;
    }

    public void simpanServis(Servis servis) {
        daftarServis.add(servis);
    }

    public List<Servis> getRiwayat(String noPolisi) {
        List<Servis> hasil = new ArrayList<>();
        for (Servis servis : daftarServis) {
            if (kunci(servis.getKendaraan().getNoPolisi()).equals(kunci(noPolisi))) {
                hasil.add(servis);
            }
        }
        return hasil;
    }

    public List<Servis> getDaftarServis() {
        return Collections.unmodifiableList(daftarServis);
    }

    // ===================== BANTUAN =====================

    private static String kunci(String noPolisi) {
        return noPolisi.replace(" ", "").toUpperCase();
    }

    public void isiDataContoh() {
        try {
            Pelanggan budi = tambahPelanggan("Budi Santoso", "081234567890", true);
            Pelanggan siti = tambahPelanggan("Siti Rahma", "085712345678", false);
            tambahKendaraan(1, "B 1234 ABC", "Honda Vario", 125, budi.getId());
            tambahKendaraan(3, "B 2500 NJA", "Kawasaki Ninja", 250, budi.getId());
            tambahKendaraan(2, "B 4321 XY", "Honda Supra", 110, budi.getId());
            tambahKendaraan(1, "F 7788 KL", "Yamaha NMAX", 155, siti.getId());
            tambahJenisServis("Ganti Oli", 15000);
            tambahJenisServis("Servis Ringan", 50000);
            tambahJenisServis("Tune Up", 75000);
            tambahJenisServis("Servis CVT", 60000);
            tambahJenisServis("Ganti Kampas Rem", 25000);
            simpanServis(buatServis("B 1234 ABC", 12000, "Oli sudah hitam",
                    List.of(getJenisServis(1), getJenisServis(4))));
            simpanServis(buatServis("F 7788 KL", 8500, "Rem kurang pakem",
                    List.of(getJenisServis(2), getJenisServis(5))));
        } catch (ValidasiException e) {
            System.out.println("Data contoh gagal dimuat: " + e.getMessage());
        }
    }

    // ===================== OVERLOADING =====================

    // Nama sama dengan getRiwayat(String noPolisi), tetapi parameternya Pelanggan:
    // mengumpulkan riwayat semua motor milik satu pelanggan sekaligus.
    public List<Servis> getRiwayat(Pelanggan pelanggan) {
        List<Servis> hasil = new ArrayList<>();
        for (Kendaraan kendaraan : pelanggan.getDaftarKendaraan()) {
            hasil.addAll(getRiwayat(kendaraan.getNoPolisi()));
        }
        return hasil;
    }
}
