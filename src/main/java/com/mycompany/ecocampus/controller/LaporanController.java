package com.mycompany.ecocampus.controller;

import java.util.ArrayList;
import java.util.List;
import com.mycompany.ecocampus.model.LaporanSampah;
/**
 * Class LaporanController bertugas mengelola seluruh proses
 * pengelolaan laporan sampah pada aplikasi EcoCampus.
 *
 * Proses yang dikelola meliputi pembuatan laporan,
 * pengambilan daftar laporan, dan perubahan status laporan.
 *
 * @author EcoCampus Team
 */
public class LaporanController {
    private final ArrayList<LaporanSampah> daftarLaporan =
            new ArrayList<>();
    private int nomorLaporan = 1;
    /**
     * Membuat laporan sampah baru.
     *
     * @param lokasi lokasi ditemukannya sampah
     * @param jenisSampah jenis sampah yang dilaporkan
     * @param deskripsi keterangan tambahan laporan
     * @return objek laporan yang berhasil dibuat
     * @throws IllegalArgumentException jika terdapat data yang kosong
     */
    public LaporanSampah buatLaporan(
            String lokasi,
            String jenisSampah,
            String deskripsi) {
        if (lokasi == null || lokasi.isBlank()
                || jenisSampah == null || jenisSampah.isBlank()
                || deskripsi == null || deskripsi.isBlank()) {
            throw new IllegalArgumentException(
                    "Semua data laporan harus diisi!"
            );
        }
        LaporanSampah laporan = new LaporanSampah(
                nomorLaporan,
                lokasi,
                jenisSampah,
                deskripsi
        );
        daftarLaporan.add(laporan);
        nomorLaporan++;

        return laporan;
    }
    /**
     * Mengambil seluruh daftar laporan yang tersimpan.
     *
     * @return daftar laporan sampah
     */
    public List<LaporanSampah> getDaftarLaporan() {
        return new ArrayList<>(daftarLaporan);
    }
    /**
     * Mengubah status penanganan laporan berdasarkan ID laporan.
     *
     * @param id ID laporan yang akan diubah
     * @param status status penanganan yang baru
     * @return true jika laporan berhasil ditemukan dan diubah,
     * false jika ID laporan tidak ditemukan
     * @throws IllegalArgumentException jika status tidak valid
     */
    public boolean ubahStatusLaporan(int id, String status) {
        if (status == null
                || (!status.equals("Menunggu Penanganan")
                && !status.equals("Sedang Diproses")
                && !status.equals("Selesai"))) {
            throw new IllegalArgumentException(
                    "Status laporan tidak valid!"
            );
        }
        for (LaporanSampah laporan : daftarLaporan) {
            if (laporan.getIdLaporan() == id) {
                laporan.setStatus(status);
                return true;
            }
        }

        return false;
    }
}