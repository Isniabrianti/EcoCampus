package com.mycompany.ecocampus.model;

/**
 * Class LaporanSampah digunakan untuk menyimpan data laporan
 * sampah yang dibuat oleh mahasiswa.
 *
 * Data yang disimpan meliputi ID laporan, NPM pelapor, lokasi,
 * jenis sampah, deskripsi, dan status penanganan.
 *
 * @author EcoCampus Team
 */
public class LaporanSampah {

    private int idLaporan;
    private String npmPelapor;
    private String lokasi;
    private String jenisSampah;
    private String deskripsi;
    private String status;

    /**
     * Constructor untuk membuat objek laporan sampah baru.
     */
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
}