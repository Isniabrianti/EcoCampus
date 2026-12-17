package com.mycompany.ecocampus.controller;

import com.mycompany.ecocampus.model.Admin;
import com.mycompany.ecocampus.model.Mahasiswa;
import com.mycompany.ecocampus.model.Pengguna;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class LoginController {

    private final ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();

    private final Mahasiswa mahasiswaBawaan = new Mahasiswa(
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

    private final String namaFile;

    public LoginController() {
        this("data/akun_mahasiswa.csv");
    }

    public LoginController(String namaFile) {
        this.namaFile = namaFile;
        buatFile();
        muatData();
    }

    private void buatFile() {
        File file = new File(namaFile);

        try {
            File folder = file.getParentFile();

            if (folder != null && !folder.exists()) {
                folder.mkdirs();
            }

            if (!file.exists()) {
                try (BufferedWriter writer =
                        new BufferedWriter(new FileWriter(file))) {

                    writer.write("nama,username,password,npm");
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal membuat file akun: " + e.getMessage());
        }
    }

    private void muatData() {
        daftarMahasiswa.clear();

        File file = new File(namaFile);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String baris;
            reader.readLine();

            while ((baris = reader.readLine()) != null) {

                if (baris.isBlank()) {
                    continue;
                }

                String[] data = baris.split(
                        ",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1
                );

                if (data.length == 4) {
                    String nama = ambilNilai(data[0]);
                    String username = ambilNilai(data[1]);
                    String password = ambilNilai(data[2]);
                    String npm = ambilNilai(data[3]);

                    if (!nama.isBlank() && !username.isBlank()
                            && !password.isBlank() && !npm.isBlank()) {

                        daftarMahasiswa.add(
                                new Mahasiswa(nama, username, password, npm)
                        );
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Gagal membaca akun: " + e.getMessage());
        }
    }

    private String ambilNilai(String nilai) {
        nilai = nilai.trim();

        if (nilai.startsWith("\"") && nilai.endsWith("\"")
                && nilai.length() >= 2) {

            nilai = nilai.substring(1, nilai.length() - 1)
                    .replace("\"\"", "\"");
        }

        return nilai;
    }

    private String formatCSV(String nilai) {
        return "\"" + nilai.replace("\"", "\"\"") + "\"";
    }

    private boolean simpanData() {
        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(namaFile))) {

            writer.write("nama,username,password,npm");
            writer.newLine();

            for (Mahasiswa mahasiswa : daftarMahasiswa) {

                writer.write(
                        formatCSV(mahasiswa.getNama()) + ","
                        + formatCSV(mahasiswa.getUsername()) + ","
                        + formatCSV(mahasiswa.getPassword()) + ","
                        + formatCSV(mahasiswa.getNpm())
                );

                writer.newLine();
            }

            return true;

        } catch (IOException e) {
            System.out.println("Gagal menyimpan akun: " + e.getMessage());
            return false;
        }
    }

    public String register(
            String nama,
            String npm,
            String username,
            String password) {

        if (nama == null || npm == null
                || username == null || password == null
                || nama.isBlank() || npm.isBlank()
                || username.isBlank() || password.isBlank()) {

            return "Semua kolom harus diisi!";
        }

        nama = nama.trim();
        npm = npm.trim();
        username = username.trim();
        password = password.trim();

        if (username.equalsIgnoreCase(admin.getUsername())
                || username.equalsIgnoreCase(mahasiswaBawaan.getUsername())) {

            return "Username sudah digunakan!";
        }

        if (npm.equals(mahasiswaBawaan.getNpm())) {
            return "NPM sudah terdaftar!";
        }

        for (Mahasiswa mahasiswa : daftarMahasiswa) {

            if (mahasiswa.getUsername().equalsIgnoreCase(username)) {
                return "Username sudah digunakan!";
            }

            if (mahasiswa.getNpm().equals(npm)) {
                return "NPM sudah terdaftar!";
            }
        }

        Mahasiswa mahasiswaBaru = new Mahasiswa(
                nama, username, password, npm
        );

        daftarMahasiswa.add(mahasiswaBaru);

        if (!simpanData()) {
            daftarMahasiswa.remove(mahasiswaBaru);
            return "Akun gagal disimpan!";
        }

        return null;
    }

    public Pengguna login(String username, String password) {

        if (username == null || password == null
                || username.isBlank() || password.isBlank()) {

            return null;
        }

        if (username.equals(mahasiswaBawaan.getUsername())
                && password.equals(mahasiswaBawaan.getPassword())) {

            return mahasiswaBawaan;
        }

        if (username.equals(admin.getUsername())
                && password.equals(admin.getPassword())) {

            return admin;
        }

        for (Mahasiswa mahasiswa : daftarMahasiswa) {

            if (username.equals(mahasiswa.getUsername())
                    && password.equals(mahasiswa.getPassword())) {

                return mahasiswa;
            }
        }

        return null;
    }
}