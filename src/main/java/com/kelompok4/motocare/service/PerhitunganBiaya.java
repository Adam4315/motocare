// BAGIAN PRESENTASI 2: Muhammad Daffa Yahya - file 3 dari 4
package com.kelompok4.motocare.service;

import com.kelompok4.motocare.model.Servis;

/**
 * Kontrak (interface) untuk cara menghitung biaya servis. BengkelManager
 * hanya mengenal interface ini, jadi rumus biaya bisa diganti dengan mudah.
 */
public interface PerhitunganBiaya {

    double TARIF_PPN = 0.11;

    void hitung(Servis servis);
}
