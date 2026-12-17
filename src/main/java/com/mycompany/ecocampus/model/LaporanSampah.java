
package com.mycompany.ecocampus.model;

/**
 * Model untuk menyimpan data laporan sampah.
 */
public class LaporanSampah {

    private int idLaporan;
    private String npmPelapor;
    private String lokasi;
    private String jenisSampah;
    private String deskripsi;
    private String status;
    private boolean diarsipkan;

    public LaporanSampah(
            int idLaporan,
            String npmPelapor,
            String lokasi,
            String jenisSampah,
            String deskripsi) {

        this.idLaporan = idLaporan;
        this.npmPelapor = npmPelapor;
        this.lokasi = lokasi;
        this.jenisSampah = jenisSampah;
        this.deskripsi = deskripsi;
        this.status = "Menunggu Penanganan";
        this.diarsipkan = false;
    }

    public int getIdLaporan() {
        return idLaporan;
    }

    public String getNpmPelapor() {
        return npmPelapor;
    }

    public String getLokasi() {
        return lokasi;
    }

    public String getJenisSampah() {
        return jenisSampah;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public String getStatus() {
        return status;
    }

    public boolean isDiarsipkan() {
        return diarsipkan;
    }

    public void setIdLaporan(int idLaporan) {
        this.idLaporan = idLaporan;
    }

    public void setNpmPelapor(String npmPelapor) {
        this.npmPelapor = npmPelapor;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    public void setJenisSampah(String jenisSampah) {
        this.jenisSampah = jenisSampah;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setDiarsipkan(boolean diarsipkan) {
        this.diarsipkan = diarsipkan;
    }
}