// BAGIAN PRESENTASI 2: Muhammad Daffa Yahya - file 2 dari 4
package com.kelompok4.motocare.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Satu transaksi servis: kendaraan apa, kapan, jenis servis apa saja,
 * dan berapa biayanya.
 */
public class Servis {

    private final String noServis;
    private final Kendaraan kendaraan;
    private final LocalDate tanggal;
    private final int kilometer;
    private final String keluhan;
    private final List<JenisServis> daftarJenis = new ArrayList<>();
    private double biayaJasa;
    private double diskon;
    private double pajak;

    public Servis(String noServis, Kendaraan kendaraan, LocalDate tanggal, int kilometer, String keluhan) {
        this.noServis = noServis;
        this.kendaraan = kendaraan;
        this.tanggal = tanggal;
        this.kilometer = kilometer;
        this.keluhan = keluhan;
    }

    public void tambahJenis(JenisServis jenis) {
        daftarJenis.add(jenis);
    }

    public void setBiaya(double biayaJasa, double diskon, double pajak) {
        this.biayaJasa = biayaJasa;
        this.diskon = diskon;
        this.pajak = pajak;
    }

    public double getTotal() {
        return biayaJasa - diskon + pajak;
    }

    public String getRingkasanJenis() {
        List<String> nama = new ArrayList<>();
        for (JenisServis jenis : daftarJenis) {
            nama.add(jenis.getNama());
        }
        return String.join(", ", nama);
    }

    public String getNoServis() {
        return noServis;
    }

    public Kendaraan getKendaraan() {
        return kendaraan;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public int getKilometer() {
        return kilometer;
    }

    public String getKeluhan() {
        return keluhan;
    }

    public List<JenisServis> getDaftarJenis() {
        return Collections.unmodifiableList(daftarJenis);
    }

    public double getBiayaJasa() {
        return biayaJasa;
    }

    public double getDiskon() {
        return diskon;
    }

    public double getPajak() {
        return pajak;
    }
}
