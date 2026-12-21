// BAGIAN PRESENTASI 1: Adam Bravia Suksma - file 4 dari 6
package com.kelompok4.motocare.model;

/**
 * Motor matic (skuter otomatis), contoh: Honda Vario, Yamaha NMAX.
 */
public class MotorMatic extends Kendaraan {

    public MotorMatic(String noPolisi, String merek, int kapasitasMesin, Pelanggan pemilik) {
        super(noPolisi, merek, kapasitasMesin, pemilik);
    }

    @Override
    public String getJenis() {
        return "Matic";
    }

    @Override
    public double getFaktorJasa() {
        return 1.0;
    }
}
