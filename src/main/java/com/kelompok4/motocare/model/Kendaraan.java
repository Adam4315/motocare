// BAGIAN PRESENTASI 1: Adam Bravia Suksma - file 3 dari 6
package com.kelompok4.motocare.model;

/**
 * Kelas abstrak untuk motor milik pelanggan. Setiap jenis motor punya
 * faktor biaya jasa sendiri, jadi method-nya dibuat abstrak dan diisi subclass.
 */
public abstract class Kendaraan {

    private final String noPolisi;
    private final String merek;
    private final int kapasitasMesin;
    private final Pelanggan pemilik;

    protected Kendaraan(String noPolisi, String merek, int kapasitasMesin, Pelanggan pemilik) {
        this.noPolisi = noPolisi;
        this.merek = merek;
        this.kapasitasMesin = kapasitasMesin;
        this.pemilik = pemilik;
    }

    public abstract String getJenis();

    public abstract double getFaktorJasa();

    public String getNoPolisi() {
        return noPolisi;
    }

    public String getMerek() {
        return merek;
    }

    public int getKapasitasMesin() {
        return kapasitasMesin;
    }

    public Pelanggan getPemilik() {
        return pemilik;
    }

    @Override
    public String toString() {
        return noPolisi + " - " + merek + " " + kapasitasMesin + "cc (" + getJenis() + ")";
    }
}
