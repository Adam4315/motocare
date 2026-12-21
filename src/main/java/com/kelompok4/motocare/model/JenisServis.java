// BAGIAN PRESENTASI 2: Muhammad Daffa Yahya - file 1 dari 4
package com.kelompok4.motocare.model;

/**
 * Jenis servis yang ditawarkan bengkel beserta tarif jasa dasarnya.
 */
public class JenisServis {

    private final String nama;
    private final double tarif;

    public JenisServis(String nama, double tarif) {
        this.nama = nama;
        this.tarif = tarif;
    }

    public String getNama() {
        return nama;
    }

    public double getTarif() {
        return tarif;
    }
}
