package com.mycompany.ecocampus.model;

/**
 * Class LaporanSampah digunakan untuk menyimpan data laporan
 * sampah yang dibuat oleh mahasiswa.
 *
 * Data yang disimpan meliputi ID laporan, lokasi, jenis sampah,
 * deskripsi, dan status penanganan.
 *
 * @author EcoCampus Team
 */
public class LaporanSampah {

    private int idLaporan;
    private String lokasi;
    private String jenisSampah;
    private String deskripsi;
    private String status;

    /**
     * Constructor untuk membuat objek laporan sampah baru.
     *
     * @param idLaporan nomor identitas laporan
     * @param lokasi lokasi ditemukannya sampah
     * @param jenisSampah jenis sampah yang dilaporkan
     * @param deskripsi keterangan tambahan mengenai sampah
     */
    public LaporanSampah(
            int idLaporan,
            String lokasi,
            String jenisSampah,
            String deskripsi) {

        this.idLaporan = idLaporan;
        this.lokasi = lokasi;
        this.jenisSampah = jenisSampah;
        this.deskripsi = deskripsi;
        this.status = "Menunggu Penanganan";
    }
    /**
     * Mengambil ID laporan.
     *
     * @return ID laporan
     */
    public int getIdLaporan() {
        return idLaporan;
    }

    /**
     * Mengambil lokasi laporan.
     *
     * @return lokasi laporan
     */
    public String getLokasi() {
        return lokasi;
    }

    /**
     * Mengambil jenis sampah.
     *
     * @return jenis sampah
     */
    public String getJenisSampah() {
        return jenisSampah;
    }

    /**
     * Mengambil deskripsi laporan.
     *
     * @return deskripsi laporan
     */
    public String getDeskripsi() {
        return deskripsi;
    }

    /**
     * Mengambil status penanganan laporan.
     *
     * @return status laporan
     */
    public String getStatus() {
        return status;
    }

    /**
     * Mengubah ID laporan.
     *
     * @param idLaporan ID laporan baru
     */
    public void setIdLaporan(int idLaporan) {
        this.idLaporan = idLaporan;
    }

    /**
     * Mengubah lokasi laporan.
     *
     * @param lokasi lokasi baru
     */
    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    /**
     * Mengubah jenis sampah.
     *
     * @param jenisSampah jenis sampah baru
     */
    public void setJenisSampah(String jenisSampah) {
        this.jenisSampah = jenisSampah;
    }

    /**
     * Mengubah deskripsi laporan.
     *
     * @param deskripsi deskripsi baru
     */
    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    /**
     * Mengubah status penanganan laporan.
     *
     * @param status status laporan yang baru
     */
    public void setStatus(String status) {
        this.status = status;
    }
}
