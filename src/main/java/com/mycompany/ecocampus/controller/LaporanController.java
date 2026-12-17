package com.mycompany.ecocampus.controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.ecocampus.model.LaporanSampah;

/**
 * Class LaporanController bertugas mengelola seluruh proses
 * pengelolaan laporan sampah pada aplikasi EcoCampus.
 *
 * Data laporan disimpan dalam file CSV.
 *
 * @author EcoCampus Team
 */
public class LaporanController {

    private final ArrayList<LaporanSampah> daftarLaporan =
            new ArrayList<>();

    private int nomorLaporan = 1;
    private final Path fileLaporan =
            Paths.get("data", "laporan.csv");

    /**
     * Constructor untuk membuat controller dan memuat data laporan.
     */
    public LaporanController() {
        buatFile();
        muatData();
    }

    /**
     * Membuat file CSV jika belum tersedia.
     */
    private void buatFile() {
        try {
            Files.createDirectories(fileLaporan.getParent());

            if (!Files.exists(fileLaporan)) {
                try (BufferedWriter writer = Files.newBufferedWriter(
                        fileLaporan, StandardCharsets.UTF_8)) {

                    writer.write(
                            "idLaporan,npmPelapor,lokasi,jenisSampah,deskripsi,status"
                    );
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Gagal membuat file laporan.csv!", e
            );
        }
    }

    /**
     * Memuat data laporan dari file CSV.
     */
    private void muatData() {
        daftarLaporan.clear();
        int idTerbesar = 0;

        try (BufferedReader reader = Files.newBufferedReader(
                fileLaporan, StandardCharsets.UTF_8)) {

            String baris;
            boolean barisPertama = true;

            while ((baris = reader.readLine()) != null) {

                if (barisPertama) {
                    barisPertama = false;
                    continue;
                }

                if (baris.isBlank()) {
                    continue;
                }

                List<String> data = bacaCSV(baris);

                if (data.size() != 6) {
                    continue;
                }

                int id = Integer.parseInt(data.get(0));

                LaporanSampah laporan = new LaporanSampah(
                        id,
                        data.get(1),
                        data.get(2),
                        data.get(3),
                        data.get(4)
                );

                laporan.setStatus(data.get(5));
                daftarLaporan.add(laporan);

                if (id > idTerbesar) {
                    idTerbesar = id;
                }
            }

            nomorLaporan = idTerbesar + 1;

        } catch (IOException | NumberFormatException e) {
            throw new IllegalStateException(
                    "Gagal membaca data laporan!", e
            );
        }
    }

    /**
     * Membaca satu baris CSV, termasuk data yang menggunakan tanda kutip.
     */
    private List<String> bacaCSV(String baris) {
        List<String> hasil = new ArrayList<>();
        StringBuilder nilai = new StringBuilder();
        boolean dalamKutipan = false;

        for (int i = 0; i < baris.length(); i++) {
            char karakter = baris.charAt(i);

            if (karakter == '"') {
                if (dalamKutipan && i + 1 < baris.length()
                        && baris.charAt(i + 1) == '"') {
                    nilai.append('"');
                    i++;
                } else {
                    dalamKutipan = !dalamKutipan;
                }
            } else if (karakter == ',' && !dalamKutipan) {
                hasil.add(nilai.toString());
                nilai.setLength(0);
            } else {
                nilai.append(karakter);
            }
        }

        hasil.add(nilai.toString());
        return hasil;
    }

    /**
     * Mengubah nilai menjadi format CSV.
     */
    private String formatCSV(String nilai) {
        return "\"" + nilai.replace("\"", "\"\"") + "\"";
    }

    /**
     * Menyimpan seluruh data laporan ke file CSV.
     */
    private void simpanData() {
        try (BufferedWriter writer = Files.newBufferedWriter(
                fileLaporan, StandardCharsets.UTF_8)) {

            writer.write(
                    "idLaporan,npmPelapor,lokasi,jenisSampah,deskripsi,status"
            );
            writer.newLine();

            for (LaporanSampah laporan : daftarLaporan) {
                writer.write(
                        laporan.getIdLaporan() + ","
                        + formatCSV(laporan.getNpmPelapor()) + ","
                        + formatCSV(laporan.getLokasi()) + ","
                        + formatCSV(laporan.getJenisSampah()) + ","
                        + formatCSV(laporan.getDeskripsi()) + ","
                        + formatCSV(laporan.getStatus())
                );

                writer.newLine();
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Gagal menyimpan data laporan!", e
            );
        }
    }

    /**
     * Membuat laporan sampah baru.
     *
     * @param npmPelapor NPM mahasiswa pembuat laporan
     * @param lokasi lokasi ditemukannya sampah
     * @param jenisSampah jenis sampah yang dilaporkan
     * @param deskripsi keterangan tambahan laporan
     * @return objek laporan yang berhasil dibuat
     */
    public LaporanSampah buatLaporan(
            String npmPelapor,
            String lokasi,
            String jenisSampah,
            String deskripsi) {

        if (npmPelapor == null || npmPelapor.isBlank()
                || lokasi == null || lokasi.isBlank()
                || jenisSampah == null || jenisSampah.isBlank()
                || deskripsi == null || deskripsi.isBlank()) {

            throw new IllegalArgumentException(
                    "Semua data laporan harus diisi!"
            );
        }

        LaporanSampah laporan = new LaporanSampah(
                nomorLaporan,
                npmPelapor,
                lokasi,
                jenisSampah,
                deskripsi
        );

        daftarLaporan.add(laporan);

        try {
            simpanData();
            nomorLaporan++;
        } catch (IllegalStateException e) {
            daftarLaporan.remove(laporan);
            throw e;
        }

        return laporan;
    }

    /**
     * Mengambil seluruh daftar laporan.
     */
    public List<LaporanSampah> getDaftarLaporan() {
        return new ArrayList<>(daftarLaporan);
    }

    /**
     * Mengambil laporan berdasarkan NPM mahasiswa.
     */
    public List<LaporanSampah> getLaporanByNpm(String npm) {
        List<LaporanSampah> hasil = new ArrayList<>();

        for (LaporanSampah laporan : daftarLaporan) {
            if (laporan.getNpmPelapor().equals(npm)) {
                hasil.add(laporan);
            }
        }

        return hasil;
    }

    /**
     * Mengubah status penanganan laporan berdasarkan ID.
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

                String statusLama = laporan.getStatus();
                laporan.setStatus(status);

                try {
                    simpanData();
                } catch (IllegalStateException e) {
                    laporan.setStatus(statusLama);
                    throw e;
                }

                return true;
            }
        }

        return false;
    }
}