package com.mycompany.ecocampus.controller;

import com.mycompany.ecocampus.model.Mahasiswa;
import com.mycompany.ecocampus.model.Admin;
import com.mycompany.ecocampus.model.Pengguna;

/**
 * Class LoginController bertugas mengelola proses login
 * pengguna pada aplikasi EcoCampus.
 *
 * Class ini memeriksa username dan password untuk menentukan
 * apakah pengguna merupakan mahasiswa atau admin.
 *
 * @author EcoCampus Team
 */
public class LoginController {
    private final Mahasiswa mahasiswa = new Mahasiswa(
            "Isni Abrianti",
            "isnimhs",
            "2006",
            "2517052039"
    );
    private final Admin admin = new Admin(
            "Admin Pak Eko",
            "admin",
            "12345678",
            "ADM01"
    );

    /**
     * Memeriksa username dan password pengguna.
     *
     * @param username username yang dimasukkan pengguna
     * @param password password yang dimasukkan pengguna
     * @return objek pengguna jika login berhasil, atau null jika gagal
     */
    public Pengguna login(String username, String password) {
        if (username == null || password == null
                || username.isBlank() || password.isBlank()) {
            return null;
        }
        if (username.equals(mahasiswa.getUsername())
                && password.equals(mahasiswa.getPassword())) {
            return mahasiswa;
        }
        if (username.equals(admin.getUsername())
                && password.equals(admin.getPassword())) {
            return admin;
        }
        return null;
    }
}