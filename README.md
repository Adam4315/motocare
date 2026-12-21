# MotoCare: Sistem Manajemen Servis Bengkel

Tugas Kelompok 4, mata kuliah Pemrograman Berorientasi Objek (PBO).

Aplikasi Java untuk bengkel motor: data pelanggan dan motornya, jenis servis, biaya servis yang dihitung otomatis, dan riwayat servis per motor atau per pelanggan. Tersedia dua tampilan yang memakai logika yang sama: GUI Swing (untuk demo) dan console dengan `Scanner`.

![Halaman Servis Baru dengan nota](docs/screenshots/5-interface-nota.png)

## Menjalankan

Butuh JDK 17 atau lebih baru.

**NetBeans:** File → Open Project → pilih folder ini (ikon Maven) → tekan **F6**. Jendela GUI terbuka (main class `com.kelompok4.motocare.gui.MainGUI`). Versi console: klik kanan `Main.java` → Run File (Shift+F6).

**Maven dari terminal:**

```
mvn compile exec:java
```

Data contoh (2 pelanggan, 4 motor, 5 jenis servis, 2 servis) otomatis dimuat setiap aplikasi dibuka. Data baru disimpan di memori dan hilang saat aplikasi ditutup.

## Struktur

| Package | Isi |
|---|---|
| `model` | `Pelanggan`, `Kendaraan` (abstract), `MotorMatic`, `MotorBebek`, `MotorSport`, `JenisServis`, `Servis` |
| `service` | `BengkelManager` (pusat logika dan validasi), `PerhitunganBiaya` (interface), `KalkulatorBiaya` |
| `exception` | `ValidasiException` |
| `menu` | Tampilan console (`Scanner`) |
| `gui` | Tampilan jendela (Swing) |

## Konsep OOP di kode

| No | Konsep | Fitur di aplikasi | Kode |
|---|---|---|---|
| 1 | Inheritance | Tambah motor Sport | `MotorSport extends Kendaraan` + `super(...)` |
| 2 | Overloading | Cari riwayat per no. polisi atau per ID pelanggan | `BengkelManager.getRiwayat(String)` dan `getRiwayat(Pelanggan)` |
| 3 | Overriding | Faktor jasa Ninja x1.5, Vario x1.0 | `@Override getFaktorJasa()` di tiap jenis motor |
| 4 | Abstract | Jenis motor hanya Matic, Bebek, Sport | `abstract class Kendaraan` |
| 5 | Interface | Hitung biaya: jasa, diskon member 10%, PPN 11% | `KalkulatorBiaya implements PerhitunganBiaya` |
| 6 | Form GUI | Isi form dan simpan pelanggan baru | `JTextField`, `JCheckBox`, `addActionListener` di `PanelPelanggan` |

Rumus biaya: tarif jenis servis × faktor jenis motor, dikurangi diskon member 10% dari biaya jasa, lalu ditambah PPN 11%.

Slide presentasi: [PDF](docs/MotoCare-5-Konsep-OOP.pdf), [PPTX](docs/MotoCare-5-Konsep-OOP.pptx), atau online di [tugas.adambravia.site](https://tugas.adambravia.site/). Screenshot tiap fitur ada di [`docs/screenshots`](docs/screenshots).

## Anggota

1. Adam Bravia Suksma: `Main`, `Pelanggan`, `Kendaraan`, `MotorMatic`, `MotorBebek`, `MotorSport`
2. Muhammad Daffa Yahya: `JenisServis`, `Servis`, `PerhitunganBiaya`, `KalkulatorBiaya`
3. Muhammad Febrian Rohim: `ValidasiException`, `BengkelManager`
4. Imam Malik Arriffa: `MenuDasar`, `MenuUtama`, `MenuPelanggan`, `MenuKendaraan`
5. Isna Salsabila: `MenuServis`, `MenuRiwayat`
