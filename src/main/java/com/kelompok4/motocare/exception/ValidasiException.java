// BAGIAN PRESENTASI 3: Muhammad Febrian Rohim - file 1 dari 2
package com.kelompok4.motocare.exception;

/**
 * Exception buatan sendiri yang dilempar ketika data yang dimasukkan
 * pengguna tidak sesuai aturan (kosong, salah format, tidak ditemukan, dll).
 */
public class ValidasiException extends Exception {

    public ValidasiException(String pesan) {
        super(pesan);
    }
}
