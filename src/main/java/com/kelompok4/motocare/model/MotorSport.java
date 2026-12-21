// BAGIAN PRESENTASI 1: Adam Bravia Suksma - file 6 dari 6
package com.kelompok4.motocare.model;

/**
 * Motor sport, contoh: Yamaha R15, Kawasaki Ninja 250.
 * Pengerjaannya lebih rumit, apalagi untuk mesin 250 cc ke atas.
 */
public class MotorSport extends Kendaraan {

    public static final int BATAS_CC_BESAR = 250;

    public MotorSport(String noPolisi, String merek, int kapasitasMesin, Pelanggan pemilik) {
        super(noPolisi, merek, kapasitasMesin, pemilik);
    }

    @Override
    public String getJenis() {
        return "Sport";
    }

    @Override
    public double getFaktorJasa() {
        if (getKapasitasMesin() >= BATAS_CC_BESAR) {
            return 1.5;
        }
        return 1.3;
    }
}
