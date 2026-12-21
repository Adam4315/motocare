// BAGIAN PRESENTASI 1: Adam Bravia Suksma - file 5 dari 6
package com.kelompok4.motocare.model;

/**
 * Motor bebek, contoh: Honda Supra, Yamaha Jupiter.
 * Mesinnya paling sederhana sehingga biaya jasanya paling murah.
 */
public class MotorBebek extends Kendaraan {

    public MotorBebek(String noPolisi, String merek, int kapasitasMesin, Pelanggan pemilik) {
        super(noPolisi, merek, kapasitasMesin, pemilik);
    }

    @Override
    public String getJenis() {
        return "Bebek";
    }

    @Override
    public double getFaktorJasa() {
        return 0.9;
    }
}
