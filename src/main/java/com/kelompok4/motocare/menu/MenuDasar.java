// BAGIAN PRESENTASI 4: Imam Malik Arriffa - file 1 dari 4
package com.kelompok4.motocare.menu;

import com.kelompok4.motocare.service.BengkelManager;
import java.util.Scanner;

/**
 * Kelas abstrak induk semua menu. Menyimpan Scanner dan BengkelManager yang
 * dipakai bersama, serta method bantu untuk membaca input dari keyboard.
 */
public abstract class MenuDasar {

    protected final Scanner input;
    protected final BengkelManager manager;

    protected MenuDasar(Scanner input, BengkelManager manager) {
        this.input = input;
        this.manager = manager;
    }

    public abstract void tampilkan();

    protected String bacaTeks(String label) {
        System.out.print(label + ": ");
        return input.nextLine().trim();
    }

    protected int bacaAngka(String label) {
        while (true) {
            String teks = bacaTeks(label);
            try {
                return Integer.parseInt(teks);
            } catch (NumberFormatException e) {
                System.out.println("  Input harus berupa angka bulat, coba lagi.");
            }
        }
    }

    protected boolean bacaYaTidak(String label) {
        return bacaTeks(label + " (y/n)").equalsIgnoreCase("y");
    }

    protected void judul(String teks) {
        System.out.println();
        System.out.println("========== " + teks + " ==========");
    }
}
