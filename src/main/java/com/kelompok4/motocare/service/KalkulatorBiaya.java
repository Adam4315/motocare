// BAGIAN PRESENTASI 2: Muhammad Daffa Yahya - file 4 dari 4
package com.kelompok4.motocare.service;

import com.kelompok4.motocare.model.JenisServis;
import com.kelompok4.motocare.model.Servis;
import java.util.Locale;

/**
 * Rumus biaya servis MotoCare:
 * 1. Biaya jasa = jumlah tarif jenis servis x faktor jenis motor
 * 2. Diskon     = 10% dari biaya jasa jika pemilik motor adalah member
 * 3. PPN 11%    = dari (biaya jasa - diskon)
 * 4. Total      = biaya jasa - diskon + PPN
 */
public class KalkulatorBiaya implements PerhitunganBiaya {

    public static final double DISKON_MEMBER = 0.10;

    @Override
    public void hitung(Servis servis) {
        double faktor = servis.getKendaraan().getFaktorJasa();
        double biayaJasa = 0;
        for (JenisServis jenis : servis.getDaftarJenis()) {
            biayaJasa += jenis.getTarif() * faktor;
        }
        double diskon = 0;
        if (servis.getKendaraan().getPemilik().isMember()) {
            diskon = biayaJasa * DISKON_MEMBER;
        }
        double pajak = (biayaJasa - diskon) * TARIF_PPN;
        servis.setBiaya(Math.round(biayaJasa), Math.round(diskon), Math.round(pajak));
    }

    public static String rupiah(double nilai) {
        return String.format(Locale.forLanguageTag("id-ID"), "Rp %,.0f", nilai);
    }
}
