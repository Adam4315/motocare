// BAGIAN PRESENTASI 1: Adam Bravia Suksma - file 2 dari 6
package com.kelompok4.motocare.model;

import com.kelompok4.motocare.exception.ValidasiException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Pelanggan bengkel. Satu pelanggan bisa memiliki beberapa motor (maksimal 5).
 * Pelanggan yang berstatus member mendapat diskon biaya jasa.
 */
public class Pelanggan {

    public static final int MAKS_KENDARAAN = 5;

    private final String id;
    private final String nama;
    private final String noTelepon;
    private final boolean member;
    private final List<Kendaraan> daftarKendaraan = new ArrayList<>();

    public Pelanggan(String id, String nama, String noTelepon, boolean member) {
        this.id = id;
        this.nama = nama;
        this.noTelepon = noTelepon;
        this.member = member;
    }

    public void tambahKendaraan(Kendaraan kendaraan) throws ValidasiException {
        if (daftarKendaraan.size() >= MAKS_KENDARAAN) {
            throw new ValidasiException(nama + " sudah punya " + MAKS_KENDARAAN
                    + " motor, tidak bisa menambah lagi.");
        }
        daftarKendaraan.add(kendaraan);
    }

    public List<Kendaraan> getDaftarKendaraan() {
        return Collections.unmodifiableList(daftarKendaraan);
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public boolean isMember() {
        return member;
    }

    @Override
    public String toString() {
        return id + " - " + nama + (member ? " [Member]" : "");
    }
}
