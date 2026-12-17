
package com.mycompany.ecocampus.controller;

import com.mycompany.ecocampus.model.LaporanSampah;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller untuk mengelola laporan sampah EcoCampus.
 * Data disimpan menggunakan file CSV.
 */
public class LaporanController {

    private final ArrayList<LaporanSampah> daftarLaporan =
            new ArrayList<>();

    private int nomorLaporan = 1;

    private final Path fileLaporan =
            Paths.get("data", "laporan.csv");

    public LaporanController() {
        buatFile();
        muatData();
    }

    // =========================================
    // MEMBUAT FILE CSV
    // =========================================

    private void buatFile() {
        try {
            Files.createDirectories(fileLaporan.getParent());

            if (!Files.exists(fileLaporan)) {
                try (BufferedWriter writer =
                        Files.newBufferedWriter(
                                fileLaporan,
                                StandardCharsets.UTF_8)) {

                    writer.write(
                            "idLaporan,npmPelapor,lokasi,jenisSampah,"
                            + "deskripsi,status,diarsipkan"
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

    // =========================================
    // MEMUAT DATA CSV
    // =========================================

    private void muatData() {
        daftarLaporan.clear();

        int idTerbesar = 0;

        try (BufferedReader reader =
                Files.newBufferedReader(
                        fileLaporan,
                        StandardCharsets.UTF_8)) {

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

                // Format lama 6 kolom, format baru 7 kolom.
                if (data.size() < 6) {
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

                boolean arsip = false;

                if (data.size() >= 7) {
                    arsip = Boolean.parseBoolean(data.get(6));
                } else if ("Selesai".equals(data.get(5))) {
                    // Migrasi laporan lama yang sudah selesai.
                    arsip = true;
                }

                laporan.setDiarsipkan(arsip);

                daftarLaporan.add(laporan);

                if (id > idTerbesar) {
                    idTerbesar = id;
                }
            }

            nomorLaporan = idTerbesar + 1;

            // Menyimpan ulang dengan format CSV terbaru.
            simpanData();

        } catch (IOException | NumberFormatException e) {
            throw new IllegalStateException(
                    "Gagal membaca data laporan!", e
            );
        }
    }

    // =========================================
    // MEMBACA FORMAT CSV
    // =========================================

    private List<String> bacaCSV(String baris) {
        List<String> hasil = new ArrayList<>();

        StringBuilder nilai = new StringBuilder();

        boolean dalamKutipan = false;

        for (int i = 0; i < baris.length(); i++) {
            char karakter = baris.charAt(i);

            if (karakter == '"') {

                if (dalamKutipan
                        && i + 1 < baris.length()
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

    // =========================================
    // FORMAT CSV
    // =========================================

    private String formatCSV(String nilai) {
        if (nilai == null) {
            nilai = "";
        }

        return "\"" + nilai.replace("\"", "\"\"") + "\"";
    }

    // =========================================
    // MENYIMPAN DATA
    // =========================================

    private void simpanData() {
        try (BufferedWriter writer =
                Files.newBufferedWriter(
                        fileLaporan,
                        StandardCharsets.UTF_8)) {

            writer.write(
                    "idLaporan,npmPelapor,lokasi,jenisSampah,"
                    + "deskripsi,status,diarsipkan"
            );

            writer.newLine();

            for (LaporanSampah laporan : daftarLaporan) {
                writer.write(
                        laporan.getIdLaporan() + ","
                        + formatCSV(laporan.getNpmPelapor()) + ","
                        + formatCSV(laporan.getLokasi()) + ","
                        + formatCSV(laporan.getJenisSampah()) + ","
                        + formatCSV(laporan.getDeskripsi()) + ","
                        + formatCSV(laporan.getStatus()) + ","
                        + laporan.isDiarsipkan()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Gagal menyimpan data laporan!", e
            );
        }
    }

    // =========================================
    // MEMBUAT LAPORAN
    // =========================================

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

    // =========================================
    // MENGAMBIL SELURUH LAPORAN
    // =========================================

    public List<LaporanSampah> getDaftarLaporan() {
        return new ArrayList<>(daftarLaporan);
    }

    // =========================================
    // MENGAMBIL LAPORAN AKTIF
    // =========================================

    public List<LaporanSampah> getDaftarLaporanAktif() {
        List<LaporanSampah> hasil = new ArrayList<>();

        for (LaporanSampah laporan : daftarLaporan) {
            if (!laporan.isDiarsipkan()) {
                hasil.add(laporan);
            }
        }

        return hasil;
    }

    // =========================================
    // MENGAMBIL LAPORAN ARSIP
    // =========================================

    public List<LaporanSampah> getDaftarLaporanArsip() {
        List<LaporanSampah> hasil = new ArrayList<>();

        for (LaporanSampah laporan : daftarLaporan) {
            if (laporan.isDiarsipkan()) {
                hasil.add(laporan);
            }
        }

        return hasil;
    }

    // =========================================
    // LAPORAN BERDASARKAN NPM
    // =========================================

    public List<LaporanSampah> getLaporanByNpm(String npm) {
        List<LaporanSampah> hasil = new ArrayList<>();

        for (LaporanSampah laporan : daftarLaporan) {
            if (laporan.getNpmPelapor().equals(npm)) {
                hasil.add(laporan);
            }
        }

        return hasil;
    }

    // =========================================
    // MENGUBAH STATUS LAPORAN
    // =========================================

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
            if (laporan.getIdLaporan() == id
                    && !laporan.isDiarsipkan()) {

                String statusLama = laporan.getStatus();
                boolean arsipLama = laporan.isDiarsipkan();

                laporan.setStatus(status);

                // Otomatis masuk arsip jika status selesai.
                laporan.setDiarsipkan(
                        "Selesai".equals(status)
                );

                try {
                    simpanData();

                } catch (IllegalStateException e) {
                    laporan.setStatus(statusLama);
                    laporan.setDiarsipkan(arsipLama);
                    throw e;
                }

                return true;
            }
        }

        return false;
    }

    // =========================================
    // MENGEMBALIKAN LAPORAN DARI ARSIP
    // =========================================

    public boolean kembalikanLaporan(int id) {
        for (LaporanSampah laporan : daftarLaporan) {
            if (laporan.getIdLaporan() == id
                    && laporan.isDiarsipkan()) {

                laporan.setDiarsipkan(false);

                try {
                    simpanData();

                } catch (IllegalStateException e) {
                    laporan.setDiarsipkan(true);
                    throw e;
                }

                return true;
            }
        }

        return false;
    }
}