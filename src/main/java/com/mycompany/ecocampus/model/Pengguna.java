package com.mycompany.ecocampus.model;
/**
 * Class Pengguna merupakan class induk yang menyimpan
 * informasi dasar pengguna aplikasi EcoCampus.
 *
 * @author EcoCampus Team
 */
public abstract class Pengguna {
    private String nama;
    private String username;
    private String password;
    /**
     * Membuat objek pengguna baru.
     *
     * @param nama nama lengkap pengguna
     * @param username nama akun pengguna
     * @param password kata sandi pengguna
     */
    public Pengguna(String nama, String username, String password) {
        this.nama = nama;
        this.username = username;
        this.password = password;
    }
    /**
     * Mengambil nama pengguna.
     *
     * @return nama pengguna
     */
    public String getNama() {
        return nama;
    }
    
    public abstract String getRole();
    
    /**
     * Mengambil username pengguna.
     *
     * @return username pengguna
     */
    public String getUsername() {
        return username;
    }
    /**
     * Mengambil password pengguna.
     *
     * @return password pengguna
     */
    public String getPassword() {
        return password;
    }
    /**
     * Mengubah nama pengguna.
     *
     * @param nama nama baru
     */
    public void setNama(String nama) {
        this.nama = nama;
    }
    /**
     * Mengubah username pengguna.
     *
     * @param username username baru
     */
    public void setUsername(String username) {
        this.username = username;
    }
    /**
     * Mengubah password pengguna.
     *
     * @param password password baru
     */
    public void setPassword(String password) {
        this.password = password;
    }
}