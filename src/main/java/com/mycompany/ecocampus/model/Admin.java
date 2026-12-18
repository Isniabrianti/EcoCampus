package com.mycompany.ecocampus.model;
/**
 * Class Admin merupakan turunan dari class Pengguna.
 * Class ini menyimpan informasi tambahan berupa ID Admin.
 *
 * @author EcoCampus Team
 */
public class Admin extends Pengguna {
    private String idAdmin;
    /**
     * Membuat objek admin baru.
     *
     * @param nama nama admin
     * @param username username admin
     * @param password password admin
     * @param idAdmin identitas admin
     */
    public Admin(String nama, String username, String password, String idAdmin) {
        super(nama, username, password);
        this.idAdmin = idAdmin;
    }
    
    @Override
    public String getRole() {
        return "Admin";
    }
    
    /**
     * Mengambil ID Admin.
     *
     * @return ID Admin
     */
    public String getIdAdmin() {
        return idAdmin;
    }
    /**
     * Mengubah ID Admin.
     *
     * @param idAdmin ID Admin baru
     */
    public void setIdAdmin(String idAdmin) {
        this.idAdmin = idAdmin;
    }
}