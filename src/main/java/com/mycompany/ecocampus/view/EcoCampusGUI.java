
package com.mycompany.ecocampus.view;

import com.mycompany.ecocampus.controller.LoginController;
import com.mycompany.ecocampus.controller.LaporanController;
import com.mycompany.ecocampus.model.Pengguna;
import com.mycompany.ecocampus.model.Mahasiswa;
import com.mycompany.ecocampus.model.LaporanSampah;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EcoCampusGUI {

    private final LoginController loginController;
    private final LaporanController laporanController;
    private final Stage stage;

    private Pengguna penggunaAktif;

    private final String HIJAU_TUA = "#214E3D";
    private final String HIJAU = "#6B9B7A";
    private final String HIJAU_MUDA = "#E5F0E7";
    private final String LATAR = "#F4F7F4";
    private final String ABU = "#718278";

    public EcoCampusGUI(
            Stage stage,
            LoginController loginController,
            LaporanController laporanController) {

        this.stage = stage;
        this.loginController = loginController;
        this.laporanController = laporanController;
    }

    // =====================================================
    // LOGIN
    // =====================================================

    public void tampilkanLogin() {

        Label logo = new Label("EcoCampus");
        logo.setFont(Font.font("Arial", 30));
        logo.setTextFill(Color.web(HIJAU_TUA));

        Label subtitle = new Label(
                "Sistem Informasi Pelaporan dan Pengelolaan Sampah"
        );

        TextField username = new TextField();
        username.setPromptText("Masukkan username");
        username.setPrefHeight(42);
        aturInput(username);

        PasswordField password = new PasswordField();
        password.setPromptText("Masukkan password");
        password.setPrefHeight(42);
        aturInput(password);

        Button masuk = tombolUtama("Masuk");
        masuk.setMaxWidth(Double.MAX_VALUE);

        Button register = tombolSekunder("Daftar Akun");
        register.setMaxWidth(Double.MAX_VALUE);

        Label pesan = new Label();
        pesan.setTextFill(Color.web("#C0392B"));

        masuk.setOnAction(e -> {

            Pengguna pengguna = loginController.login(
                    username.getText(),
                    password.getText()
            );

            if (pengguna == null) {
                pesan.setText("Username atau password salah!");
                return;
            }

            penggunaAktif = pengguna;

            if (pengguna instanceof Mahasiswa) {
                tampilkanDashboardMahasiswa();
            } else {
                tampilkanDashboardAdmin();
            }
        });

        register.setOnAction(e -> tampilkanRegister());

        VBox form = new VBox(
                12,
                new Label("Selamat Datang!"),
                new Label("Username"),
                username,
                new Label("Password"),
                password,
                masuk,
                pesan,
                register
        );

        VBox card = buatCard(logo, subtitle, form);

        VBox halaman = new VBox(card);
        halaman.setAlignment(Pos.CENTER);
        halaman.setPadding(new Insets(30));
        halaman.setStyle("-fx-background-color: " + LATAR + ";");

        stage.setTitle("EcoCampus - Login");
        stage.setScene(new Scene(halaman, 1100, 700));
        stage.show();
    }

    // =====================================================
    // REGISTER
    // =====================================================

    public void tampilkanRegister() {

        Label logo = new Label("EcoCampus");
        logo.setFont(Font.font("Arial", 30));
        logo.setTextFill(Color.web(HIJAU_TUA));

        TextField nama = new TextField();
        nama.setPromptText("Nama lengkap");
        aturInput(nama);

        TextField npm = new TextField();
        npm.setPromptText("NPM");
        aturInput(npm);

        TextField username = new TextField();
        username.setPromptText("Username");
        aturInput(username);

        PasswordField password = new PasswordField();
        password.setPromptText("Password");
        aturInput(password);

        PasswordField konfirmasi = new PasswordField();
        konfirmasi.setPromptText("Konfirmasi password");
        aturInput(konfirmasi);

        Label pesan = new Label();
        pesan.setWrapText(true);
        pesan.setTextFill(Color.web("#C0392B"));

        Button daftar = tombolUtama("Daftar");
        Button kembali = tombolSekunder("Kembali ke Login");

        daftar.setMaxWidth(Double.MAX_VALUE);
        kembali.setMaxWidth(Double.MAX_VALUE);

        daftar.setOnAction(e -> {

            if (nama.getText().isBlank()
                    || npm.getText().isBlank()
                    || username.getText().isBlank()
                    || password.getText().isBlank()
                    || konfirmasi.getText().isBlank()) {

                pesan.setText("Semua kolom harus diisi!");
                return;
            }

            if (!password.getText().equals(konfirmasi.getText())) {
                pesan.setText("Konfirmasi password tidak sama!");
                return;
            }

            String hasil = loginController.register(
                    nama.getText(),
                    npm.getText(),
                    username.getText(),
                    password.getText()
            );

            if (hasil != null) {
                pesan.setText(hasil);
                return;
            }

            tampilkanPesan(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Akun berhasil dibuat!"
            );

            tampilkanLogin();
        });

        kembali.setOnAction(e -> tampilkanLogin());

        VBox form = new VBox(
                10,
                new Label("Daftar Akun Baru"),
                new Label("Nama Lengkap"), nama,
                new Label("NPM"), npm,
                new Label("Username"), username,
                new Label("Password"), password,
                new Label("Konfirmasi Password"), konfirmasi,
                daftar,
                pesan,
                kembali
        );

        VBox card = buatCard(logo, form);

        VBox halaman = new VBox(card);
        halaman.setAlignment(Pos.CENTER);
        halaman.setPadding(new Insets(25));
        halaman.setStyle("-fx-background-color: " + LATAR + ";");

        stage.setTitle("EcoCampus - Register");
        stage.setScene(new Scene(halaman, 1100, 700));
        stage.show();
    }

    // =====================================================
    // DASHBOARD MAHASISWA
    // =====================================================

    public void tampilkanDashboardMahasiswa() {

        BorderPane halaman = new BorderPane();
        halaman.setLeft(buatSidebarMahasiswa());

        Mahasiswa mahasiswa = (Mahasiswa) penggunaAktif;

        List<LaporanSampah> daftar =
                laporanController.getLaporanByNpm(mahasiswa.getNpm());

        int menunggu = 0;
        int diproses = 0;
        int selesai = 0;

        for (LaporanSampah laporan : daftar) {

            if (laporan.getStatus().equals("Menunggu Penanganan")) {
                menunggu++;
            } else if (laporan.getStatus().equals("Sedang Diproses")) {
                diproses++;
            } else if (laporan.getStatus().equals("Selesai")) {
                selesai++;
            }
        }

        Label judul = judulHalaman("Dashboard Mahasiswa");

        Label sapaan = new Label(
                "Selamat datang, " + mahasiswa.getNama() + "!"
        );

        HBox statistik = new HBox(
                15,
                buatKartuStatistik("Total Laporan", daftar.size(), HIJAU_MUDA),
                buatKartuStatistik("Menunggu", menunggu, "#FFF2D9"),
                buatKartuStatistik("Diproses", diproses, "#E4ECFA"),
                buatKartuStatistik("Selesai", selesai, "#DFF3E7")
        );

        Label judulTabel = new Label("Riwayat Laporan");

        TableView<LaporanSampah> tabel =
                buatTabelLaporan(daftar);

        VBox konten = new VBox(
                22,
                judul,
                sapaan,
                statistik,
                judulTabel,
                tabel
        );

        aturKonten(konten, tabel);

        halaman.setCenter(konten);

        tampilkanScene(
                halaman,
                "EcoCampus - Dashboard Mahasiswa"
        );
    }

    // =====================================================
    // FORM LAPORAN
    // =====================================================

    public void tampilkanFormLaporan() {

        BorderPane halaman = new BorderPane();
        halaman.setLeft(buatSidebarMahasiswa());

        Label judul = judulHalaman("Buat Laporan Sampah");

        ComboBox<String> lokasi = new ComboBox<>(
                FXCollections.observableArrayList(
                        "Dekanat",
                        "Kimia",
                        "Biologi",
                        "Ilmu Komputer",
                        "Matematika",
                        "Fisika",
                        "Mipa Terpadu",
                        "Laboratorium Terpadu"
                )
        );

        lokasi.setPromptText("Pilih lokasi");
        lokasi.setMaxWidth(Double.MAX_VALUE);

        ComboBox<String> jenis = new ComboBox<>(
                FXCollections.observableArrayList(
                        "Plastik",
                        "Organik",
                        "Kertas",
                        "Logam",
                        "Lainnya"
                )
        );

        jenis.setPromptText("Pilih jenis sampah");
        jenis.setMaxWidth(Double.MAX_VALUE);

        TextArea deskripsi = new TextArea();
        deskripsi.setPromptText("Deskripsi laporan...");
        deskripsi.setWrapText(true);
        deskripsi.setPrefRowCount(5);

        Label pesan = new Label();
        pesan.setTextFill(Color.web("#C0392B"));

        Button simpan = tombolUtama("Kirim Laporan");
        Button kembali = tombolSekunder("Kembali");

        simpan.setOnAction(e -> {

            if (lokasi.getValue() == null
                    || jenis.getValue() == null
                    || deskripsi.getText().isBlank()) {

                pesan.setText("Semua data harus diisi!");
                return;
            }

            try {

                Mahasiswa mahasiswa = (Mahasiswa) penggunaAktif;

                laporanController.buatLaporan(
                        mahasiswa.getNpm(),
                        lokasi.getValue(),
                        jenis.getValue(),
                        deskripsi.getText()
                );

                tampilkanPesan(
                        Alert.AlertType.INFORMATION,
                        "Berhasil",
                        "Laporan berhasil dikirim!"
                );

                tampilkanDashboardMahasiswa();

            } catch (RuntimeException ex) {
                pesan.setText(ex.getMessage());
            }
        });

        kembali.setOnAction(e -> tampilkanDashboardMahasiswa());

        VBox form = new VBox(
                12,
                judul,
                new Label("Lokasi"),
                lokasi,
                new Label("Jenis Sampah"),
                jenis,
                new Label("Deskripsi"),
                deskripsi,
                new HBox(10, simpan, kembali),
                pesan
        );

        form.setMaxWidth(650);
        form.setPadding(new Insets(30));
        form.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 15;"
        );

        VBox pembungkus = new VBox(form);
        pembungkus.setAlignment(Pos.TOP_CENTER);
        pembungkus.setPadding(new Insets(30));
        pembungkus.setStyle("-fx-background-color: " + LATAR + ";");

        halaman.setCenter(pembungkus);

        tampilkanScene(
                halaman,
                "EcoCampus - Buat Laporan"
        );
    }

    // =====================================================
    // RIWAYAT MAHASISWA
    // =====================================================

    public void tampilkanRiwayatMahasiswa() {

        BorderPane halaman = new BorderPane();
        halaman.setLeft(buatSidebarMahasiswa());

        Mahasiswa mahasiswa = (Mahasiswa) penggunaAktif;

        List<LaporanSampah> daftar =
                laporanController.getLaporanByNpm(mahasiswa.getNpm());

        Label judul = judulHalaman("Riwayat Laporan");

        Label jumlah = new Label(
                "Total laporan: " + daftar.size()
        );

        TableView<LaporanSampah> tabel =
                buatTabelLaporan(daftar);

        VBox konten = new VBox(20, judul, jumlah, tabel);

        aturKonten(konten, tabel);

        halaman.setCenter(konten);

        tampilkanScene(
                halaman,
                "EcoCampus - Riwayat Laporan"
        );
    }

    // =====================================================
    // DASHBOARD ADMIN
    // =====================================================

    public void tampilkanDashboardAdmin() {

        BorderPane halaman = new BorderPane();
        halaman.setLeft(buatSidebarAdmin());

        List<LaporanSampah> aktif =
                laporanController.getDaftarLaporanAktif();

        int totalArsip =
                laporanController.getDaftarLaporanArsip().size();

        Label judul = judulHalaman("Dashboard Admin");

        Label keterangan = new Label(
                "Ringkasan pengelolaan laporan sampah kampus."
        );

        HBox statistik = new HBox(
                15,
                buatKartuStatistik(
                        "Laporan Aktif",
                        aktif.size(),
                        HIJAU_MUDA
                ),
                buatKartuStatistik(
                        "Menunggu",
                        hitungStatus("Menunggu Penanganan"),
                        "#FFF2D9"
                ),
                buatKartuStatistik(
                        "Diproses",
                        hitungStatus("Sedang Diproses"),
                        "#E4ECFA"
                ),
                buatKartuStatistik(
                        "Total Arsip",
                        totalArsip,
                        "#DFF3E7"
                )
        );

        Label judulTerbaru = new Label(
                "5 Laporan Aktif Terbaru"
        );

        List<LaporanSampah> terbaru =
                new ArrayList<>(aktif);

        Collections.reverse(terbaru);

        if (terbaru.size() > 5) {
            terbaru = new ArrayList<>(
                    terbaru.subList(0, 5)
            );
        }

        TableView<LaporanSampah> tabel =
                buatTabelLaporan(terbaru);

        Button lihatSemua =
                tombolUtama("Lihat Semua Laporan");

        lihatSemua.setOnAction(
                e -> tampilkanSemuaLaporanAdmin()
        );

        VBox konten = new VBox(
                22,
                judul,
                keterangan,
                statistik,
                judulTerbaru,
                tabel,
                lihatSemua
        );

        aturKonten(konten, tabel);

        halaman.setCenter(konten);

        tampilkanScene(
                halaman,
                "EcoCampus - Dashboard Admin"
        );
    }

    // =====================================================
    // SEMUA LAPORAN ADMIN
    // =====================================================

    public void tampilkanSemuaLaporanAdmin() {

        BorderPane halaman = new BorderPane();
        halaman.setLeft(buatSidebarAdmin());

        Label judul = judulHalaman("Semua Laporan");

        Label keterangan = new Label(
                "Kelola laporan aktif dan ubah status penanganannya. "
                + "Status Selesai akan otomatis memindahkan laporan ke Arsip."
        );

        keterangan.setWrapText(true);

        List<LaporanSampah> aktif =
                laporanController.getDaftarLaporanAktif();

        TableView<LaporanSampah> tabel =
                buatTabelLaporan(aktif);

        Label jumlah = new Label(
                "Jumlah laporan aktif: " + aktif.size()
        );

        ComboBox<String> pilihanStatus = new ComboBox<>(
                FXCollections.observableArrayList(
                        "Menunggu Penanganan",
                        "Sedang Diproses",
                        "Selesai"
                )
        );

        pilihanStatus.setPromptText("Pilih status baru");

        Button ubahStatus =
                tombolUtama("Simpan Status");

        Label pesan = new Label();
        pesan.setWrapText(true);

        ubahStatus.setOnAction(e -> {

            LaporanSampah laporan =
                    tabel.getSelectionModel().getSelectedItem();

            if (laporan == null) {
                pesan.setText("Pilih laporan terlebih dahulu!");
                return;
            }

            if (pilihanStatus.getValue() == null) {
                pesan.setText("Pilih status baru!");
                return;
            }

            try {

                boolean berhasil =
                        laporanController.ubahStatusLaporan(
                                laporan.getIdLaporan(),
                                pilihanStatus.getValue()
                        );

                if (berhasil) {

                    if ("Selesai".equals(pilihanStatus.getValue())) {

                        tampilkanPesan(
                                Alert.AlertType.INFORMATION,
                                "Laporan Diarsipkan",
                                "Status berhasil diubah menjadi Selesai. "
                                + "Laporan otomatis masuk ke Arsip."
                        );

                    } else {

                        tampilkanPesan(
                                Alert.AlertType.INFORMATION,
                                "Berhasil",
                                "Status laporan berhasil diperbarui."
                        );
                    }

                    tampilkanSemuaLaporanAdmin();

                } else {

                    pesan.setText(
                            "Laporan tidak ditemukan atau sudah diarsipkan."
                    );
                }

            } catch (RuntimeException ex) {
                pesan.setText(ex.getMessage());
            }
        });

        HBox aksi = new HBox(
                12,
                pilihanStatus,
                ubahStatus
        );

        VBox konten = new VBox(
                18,
                judul,
                keterangan,
                jumlah,
                tabel,
                aksi,
                pesan
        );

        aturKonten(konten, tabel);

        halaman.setCenter(konten);

        tampilkanScene(
                halaman,
                "EcoCampus - Semua Laporan"
        );
    }

    // =====================================================
    // ARSIP LAPORAN ADMIN
    // =====================================================

    public void tampilkanArsipLaporan() {

        BorderPane halaman = new BorderPane();
        halaman.setLeft(buatSidebarAdmin());

        Label judul = judulHalaman("Arsip Laporan");

        Label keterangan = new Label(
                "Daftar laporan yang sudah selesai ditangani."
        );

        List<LaporanSampah> arsip =
                laporanController.getDaftarLaporanArsip();

        TableView<LaporanSampah> tabel =
                buatTabelLaporan(arsip);

        Label jumlah = new Label(
                "Jumlah laporan di arsip: " + arsip.size()
        );

        Button kembalikan = tombolSekunder(
                "Kembalikan ke Laporan Aktif"
        );

        Label pesan = new Label();
        pesan.setWrapText(true);

        kembalikan.setOnAction(e -> {

            LaporanSampah laporan =
                    tabel.getSelectionModel().getSelectedItem();

            if (laporan == null) {
                pesan.setText("Pilih laporan terlebih dahulu!");
                return;
            }

            Alert konfirmasi = new Alert(
                    Alert.AlertType.CONFIRMATION
            );

            konfirmasi.setTitle("Konfirmasi");
            konfirmasi.setHeaderText("Kembalikan laporan?");
            konfirmasi.setContentText(
                    "Laporan #" + laporan.getIdLaporan()
                    + " akan dikembalikan ke daftar aktif."
            );

            if (konfirmasi.showAndWait().orElse(ButtonType.CANCEL)
                    != ButtonType.OK) {
                return;
            }

            try {

                boolean berhasil =
                        laporanController.kembalikanLaporan(
                                laporan.getIdLaporan()
                        );

                if (berhasil) {

                    tampilkanPesan(
                            Alert.AlertType.INFORMATION,
                            "Berhasil",
                            "Laporan berhasil dikembalikan."
                    );

                    tampilkanArsipLaporan();

                } else {

                    pesan.setText("Laporan gagal dikembalikan.");
                }

            } catch (RuntimeException ex) {
                pesan.setText(ex.getMessage());
            }
        });

        VBox konten = new VBox(
                18,
                judul,
                keterangan,
                jumlah,
                tabel,
                kembalikan,
                pesan
        );

        aturKonten(konten, tabel);

        halaman.setCenter(konten);

        tampilkanScene(
                halaman,
                "EcoCampus - Arsip Laporan"
        );
    }

    // =====================================================
    // SIDEBAR MAHASISWA
    // =====================================================

    private VBox buatSidebarMahasiswa() {

        Label logo = new Label("EcoCampus");
        logo.setFont(Font.font("Arial", 22));
        logo.setTextFill(Color.WHITE);

        Button dashboard =
                tombolMenu("Dashboard Mahasiswa");

        Button laporan =
                tombolMenu("Buat Laporan");

        Button riwayat =
                tombolMenu("Riwayat Laporan");

        Button logout =
                tombolMenu("Keluar");

        dashboard.setOnAction(
                e -> tampilkanDashboardMahasiswa()
        );

        laporan.setOnAction(
                e -> tampilkanFormLaporan()
        );

        riwayat.setOnAction(
                e -> tampilkanRiwayatMahasiswa()
        );

        logout.setOnAction(e -> keluar());

        Region ruang = new Region();
        VBox.setVgrow(ruang, Priority.ALWAYS);

        VBox sidebar = new VBox(
                18,
                logo,
                new Separator(),
                dashboard,
                laporan,
                riwayat,
                ruang,
                logout
        );

        aturSidebar(sidebar);

        return sidebar;
    }

    // =====================================================
    // SIDEBAR ADMIN
    // =====================================================

    private VBox buatSidebarAdmin() {

        Label logo = new Label("EcoCampus");
        logo.setFont(Font.font("Arial", 22));
        logo.setTextFill(Color.WHITE);

        Button dashboard =
                tombolMenu("Dashboard");

        Button semuaLaporan =
                tombolMenu("Semua Laporan");

        Button arsip =
                tombolMenu("Arsip Laporan");

        Button logout =
                tombolMenu("Keluar");

        dashboard.setOnAction(
                e -> tampilkanDashboardAdmin()
        );

        semuaLaporan.setOnAction(
                e -> tampilkanSemuaLaporanAdmin()
        );

        arsip.setOnAction(
                e -> tampilkanArsipLaporan()
        );

        logout.setOnAction(e -> keluar());

        Region ruang = new Region();
        VBox.setVgrow(ruang, Priority.ALWAYS);

        VBox sidebar = new VBox(
                18,
                logo,
                new Separator(),
                dashboard,
                semuaLaporan,
                arsip,
                ruang,
                logout
        );

        aturSidebar(sidebar);

        return sidebar;
    }

    // =====================================================
    // TABEL LAPORAN
    // =====================================================

    private TableView<LaporanSampah> buatTabelLaporan() {

        TableView<LaporanSampah> tabel =
                new TableView<>();

        TableColumn<LaporanSampah, Integer> kolomId =
                new TableColumn<>("ID");

        kolomId.setCellValueFactory(
                new PropertyValueFactory<>("idLaporan")
        );

        TableColumn<LaporanSampah, String> kolomNpm =
                new TableColumn<>("NPM Pelapor");

        kolomNpm.setCellValueFactory(
                new PropertyValueFactory<>("npmPelapor")
        );

        TableColumn<LaporanSampah, String> kolomLokasi =
                new TableColumn<>("Lokasi");

        kolomLokasi.setCellValueFactory(
                new PropertyValueFactory<>("lokasi")
        );

        TableColumn<LaporanSampah, String> kolomJenis =
                new TableColumn<>("Jenis Sampah");

        kolomJenis.setCellValueFactory(
                new PropertyValueFactory<>("jenisSampah")
        );

        TableColumn<LaporanSampah, String> kolomDeskripsi =
                new TableColumn<>("Deskripsi");

        kolomDeskripsi.setCellValueFactory(
                new PropertyValueFactory<>("deskripsi")
        );

        TableColumn<LaporanSampah, String> kolomStatus =
                new TableColumn<>("Status");

        kolomStatus.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        tabel.getColumns().addAll(
                kolomId,
                kolomNpm,
                kolomLokasi,
                kolomJenis,
                kolomDeskripsi,
                kolomStatus
        );

        tabel.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        tabel.setPrefHeight(350);

        return tabel;
    }

    private TableView<LaporanSampah> buatTabelLaporan(
            List<LaporanSampah> daftar) {

        TableView<LaporanSampah> tabel =
                buatTabelLaporan();

        tabel.setItems(
                FXCollections.observableArrayList(daftar)
        );

        return tabel;
    }

    // =====================================================
    // KARTU STATISTIK
    // =====================================================

    private VBox buatKartuStatistik(
            String judul,
            int angka,
            String warna) {

        Label nama = new Label(judul);
        nama.setTextFill(Color.web(ABU));

        Label nilai = new Label(
                String.valueOf(angka)
        );

        nilai.setFont(Font.font("Arial", 27));
        nilai.setTextFill(Color.web(HIJAU_TUA));

        VBox kartu = new VBox(
                12,
                nama,
                nilai
        );

        kartu.setPadding(new Insets(20));
        kartu.setMinWidth(130);

        kartu.setStyle(
                "-fx-background-color: " + warna + ";"
                + "-fx-background-radius: 12;"
        );

        HBox.setHgrow(kartu, Priority.ALWAYS);

        return kartu;
    }

    // =====================================================
    // HITUNG STATUS AKTIF
    // =====================================================

    private int hitungStatus(String status) {

        int jumlah = 0;

        for (LaporanSampah laporan :
                laporanController.getDaftarLaporanAktif()) {

            if (status.equals(laporan.getStatus())) {
                jumlah++;
            }
        }

        return jumlah;
    }

    // =====================================================
    // KOMPONEN GUI
    // =====================================================

    private Label judulHalaman(String teks) {

        Label judul = new Label(teks);
        judul.setFont(Font.font("Arial", 26));
        judul.setTextFill(Color.web(HIJAU_TUA));

        return judul;
    }

    private VBox buatCard(
            javafx.scene.Node... isi) {

        VBox card = new VBox(18, isi);
        card.setPadding(new Insets(35));
        card.setMaxWidth(440);

        card.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 18;"
                + "-fx-effect: dropshadow(gaussian, "
                + "rgba(0,0,0,0.12), 20, 0, 0, 5);"
        );

        return card;
    }

    private void aturKonten(
            VBox konten,
            TableView<?> tabel) {

        konten.setPadding(new Insets(30));

        konten.setStyle(
                "-fx-background-color: " + LATAR + ";"
        );

        VBox.setVgrow(tabel, Priority.ALWAYS);
    }

    private void aturSidebar(VBox sidebar) {

        sidebar.setPadding(
                new Insets(25, 18, 25, 18)
        );

        sidebar.setPrefWidth(235);

        sidebar.setStyle(
                "-fx-background-color: " + HIJAU_TUA + ";"
        );
    }

    private void aturInput(Control input) {

        input.setStyle(
                "-fx-background-color: #F7F9F7;"
                + "-fx-border-color: #DCE6DE;"
                + "-fx-border-radius: 7;"
                + "-fx-background-radius: 7;"
                + "-fx-padding: 10;"
        );
    }

    // =====================================================
    // TOMBOL
    // =====================================================

    private Button tombolUtama(String teks) {

        Button tombol = new Button(teks);

        tombol.setPrefHeight(40);
        tombol.setPadding(
                new Insets(10, 20, 10, 20)
        );

        tombol.setStyle(
                "-fx-background-color: " + HIJAU_TUA + ";"
                + "-fx-text-fill: white;"
                + "-fx-font-size: 13px;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 8;"
                + "-fx-cursor: hand;"
        );

        return tombol;
    }

    private Button tombolSekunder(String teks) {

        Button tombol = new Button(teks);

        tombol.setPrefHeight(40);
        tombol.setPadding(
                new Insets(10, 20, 10, 20)
        );

        tombol.setStyle(
                "-fx-background-color: " + HIJAU_MUDA + ";"
                + "-fx-text-fill: " + HIJAU_TUA + ";"
                + "-fx-font-size: 13px;"
                + "-fx-background-radius: 8;"
                + "-fx-cursor: hand;"
        );

        return tombol;
    }

    private Button tombolMenu(String teks) {

        Button tombol = new Button(teks);

        tombol.setMaxWidth(Double.MAX_VALUE);
        tombol.setAlignment(Pos.CENTER_LEFT);
        tombol.setPadding(
                new Insets(12, 15, 12, 15)
        );

        tombol.setStyle(
                "-fx-background-color: transparent;"
                + "-fx-text-fill: white;"
                + "-fx-font-size: 14px;"
                + "-fx-background-radius: 8;"
                + "-fx-cursor: hand;"
        );

        return tombol;
    }

    // =====================================================
    // LOGOUT
    // =====================================================

    private void keluar() {

        penggunaAktif = null;
        tampilkanLogin();
    }

    // =====================================================
    // ALERT
    // =====================================================

    private void tampilkanPesan(
            Alert.AlertType tipe,
            String judul,
            String isi) {

        Alert alert = new Alert(tipe);

        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(isi);

        alert.showAndWait();
    }

    // =====================================================
    // MENAMPILKAN SCENE
    // =====================================================

    private void tampilkanScene(
            BorderPane halaman,
            String judul) {

        stage.setTitle(judul);

        stage.setScene(
                new Scene(halaman, 1200, 750)
        );

        stage.show();
    }
}