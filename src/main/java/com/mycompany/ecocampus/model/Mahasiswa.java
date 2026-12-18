package com.mycompany.ecocampus.model;
/**
 * Class Mahasiswa merupakan turunan dari class Pengguna.
 * Class ini menyimpan informasi tambahan berupa NPM mahasiswa.
 *
 * @author EcoCampus Team
 */
public class Mahasiswa extends Pengguna {
    private String npm;
    /**
     * Membuat objek mahasiswa baru.
     *
     * @param nama nama mahasiswa
     * @param username username mahasiswa
     * @param password password mahasiswa
     * @param npm nomor pokok mahasiswa
     */
    public Mahasiswa(String nama, String username, String password, String npm) {
        super(nama, username, password);
        this.npm = npm;
    }
    
    @Override
    public String getRole() {
        return "Mahasiswa";
    }
    /**
     * Mengambil NPM mahasiswa.
     *
     * @return NPM mahasiswa
     */
    public String getNpm() {
        return npm;
    }
    /**
     * Mengubah NPM mahasiswa.
     *
     * @param npm NPM baru
     */
    public void setNpm(String npm) {
        this.npm = npm;
    }
}