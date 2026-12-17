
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

public class EcoCampusGUI {

    private final LoginController loginController;
    private final LaporanController laporanController;
    private final Stage stage;

    private Pengguna penggunaAktif;

    private final String HIJAU_TUA = "#214E3D";
    private final String HIJAU = "#6B9B7A";
    private final String HIJAU_MUDA = "#E5F0E7";
    private final String PUTIH = "#FFFFFF";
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

    // =========================
    // HALAMAN LOGIN
    // =========================

    public void tampilkanLogin() {

        Label logo = new Label("🌿 EcoCampus");
        logo.setFont(Font.font("Arial", 30));
        logo.setTextFill(Color.web(HIJAU_TUA));

        Label subtitle = new Label(
                "Sistem Informasi Pelaporan dan Pengelolaan Sampah"
        );
        subtitle.setWrapText(true);
        subtitle.setTextFill(Color.web(ABU));

        Label judul = new Label("Selamat Datang!");
        judul.setFont(Font.font("Arial", 23));
        judul.setTextFill(Color.web(HIJAU_TUA));

        Label keterangan = new Label(
                "Silakan masuk untuk melanjutkan"
        );
        keterangan.setTextFill(Color.web(ABU));

        TextField username = new TextField();
        username.setPromptText("Masukkan username");
        username.setPrefHeight(42);
        aturInput(username);

        PasswordField password = new PasswordField();
        password.setPromptText("Masukkan password");
        password.setPrefHeight(42);
        aturInput(password);

        Button tombolLogin = tombolUtama("Masuk");
        tombolLogin.setMaxWidth(Double.MAX_VALUE);

        Button tombolRegister = tombolSekunder("Daftar Akun");
        tombolRegister.setMaxWidth(Double.MAX_VALUE);
        tombolRegister.setOnAction(e -> tampilkanRegister());

        Label pesan = new Label();
        pesan.setTextFill(Color.web("#C0392B"));

        tombolLogin.setOnAction(e -> {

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

        VBox form = new VBox(
                12,
                judul,
                keterangan,
                new Label("Username"),
                username,
                new Label("Password"),
                password,
                tombolLogin,
                pesan,
                tombolRegister
        );

        form.setAlignment(Pos.CENTER_LEFT);

        VBox card = new VBox(20, logo, subtitle, form);
        card.setPadding(new Insets(35));
        card.setMaxWidth(420);
        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 18;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.12), 20, 0, 0, 5);"
        );

        VBox halaman = new VBox(card);
        halaman.setAlignment(Pos.CENTER);
        halaman.setPadding(new Insets(30));
        halaman.setStyle("-fx-background-color: " + LATAR + ";");

        stage.setTitle("EcoCampus - Login");
        stage.setScene(new Scene(halaman, 1100, 700));
        stage.show();
    }

    // =========================
    // HALAMAN REGISTER
    // =========================

    public void tampilkanRegister() {

        Label logo = new Label("🌿 EcoCampus");
        logo.setFont(Font.font("Arial", 30));
        logo.setTextFill(Color.web(HIJAU_TUA));

        Label subtitle = new Label("Buat akun mahasiswa EcoCampus");
        subtitle.setTextFill(Color.web(ABU));

        Label judul = new Label("Daftar Akun Baru");
        judul.setFont(Font.font("Arial", 23));
        judul.setTextFill(Color.web(HIJAU_TUA));
        judul.setMaxWidth(Double.MAX_VALUE);
        judul.setAlignment(Pos.CENTER);

        Label keterangan = new Label(
                "Silakan isi data diri untuk membuat akun."
        );
        keterangan.setTextFill(Color.web(ABU));
        keterangan.setMaxWidth(Double.MAX_VALUE);
        keterangan.setAlignment(Pos.CENTER);

        TextField nama = new TextField();
        nama.setPromptText("Masukkan nama lengkap");
        nama.setPrefHeight(42);
        aturInput(nama);

        TextField npm = new TextField();
        npm.setPromptText("Masukkan NPM");
        npm.setPrefHeight(42);
        aturInput(npm);

        TextField username = new TextField();
        username.setPromptText("Buat username");
        username.setPrefHeight(42);
        aturInput(username);

        PasswordField password = new PasswordField();
        password.setPromptText("Buat password");
        password.setPrefHeight(42);
        aturInput(password);

        PasswordField konfirmasi = new PasswordField();
        konfirmasi.setPromptText("Ulangi password");
        konfirmasi.setPrefHeight(42);
        aturInput(konfirmasi);

        Label pesan = new Label();
        pesan.setWrapText(true);
        pesan.setTextFill(Color.web("#C0392B"));

        Button daftar = tombolUtama("Daftar");
        daftar.setMaxWidth(Double.MAX_VALUE);

        Button kembali = tombolSekunder("Kembali ke Login");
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
                    "Registrasi Berhasil",
                    "Akun berhasil dibuat. Silakan login."
            );

            tampilkanLogin();
        });

        kembali.setOnAction(e -> tampilkanLogin());

        VBox form = new VBox(
                10,
                judul,
                keterangan,
                new Label("Nama Lengkap"), nama,
                new Label("NPM"), npm,
                new Label("Username"), username,
                new Label("Password"), password,
                new Label("Konfirmasi Password"), konfirmasi,
                daftar,
                pesan,
                kembali
        );

        form.setAlignment(Pos.CENTER_LEFT);

        VBox card = new VBox(18, logo, subtitle, form);
        card.setPadding(new Insets(30));
        card.setMaxWidth(440);
        card.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 18;"
                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.12), 20, 0, 0, 5);"
        );

        VBox isiScroll = new VBox(card);
        isiScroll.setAlignment(Pos.CENTER);
        isiScroll.setPadding(new Insets(5));

        ScrollPane scroll = new ScrollPane(isiScroll);
        scroll.setFitToWidth(true);
        scroll.setMaxWidth(500);
        scroll.setPrefWidth(500);
        scroll.setStyle("-fx-background-color: transparent;");

        VBox halaman = new VBox(scroll);
        halaman.setAlignment(Pos.CENTER);
        halaman.setPadding(new Insets(25));
        halaman.setStyle("-fx-background-color: " + LATAR + ";");

        stage.setTitle("EcoCampus - Register");
        stage.setScene(new Scene(halaman, 1100, 700));
        stage.show();
    }

    // =========================
    // DASHBOARD MAHASISWA
    // =========================

    public void tampilkanDashboardMahasiswa() {

        BorderPane halaman = new BorderPane();
        halaman.setLeft(buatSidebarMahasiswa());

        Label judul = new Label("Dashboard Mahasiswa");
        judul.setFont(Font.font("Arial", 26));
        judul.setTextFill(Color.web(HIJAU_TUA));

        Label sapaan = new Label(
                "Selamat datang, " + penggunaAktif.getNama()
                + "! Pantau laporan sampah lingkungan kampus."
        );
        sapaan.setTextFill(Color.web(ABU));

        VBox header = new VBox(8, judul, sapaan);

        int total = laporanController.getDaftarLaporan().size();
        int menunggu = hitungStatus("Menunggu Penanganan");
        int diproses = hitungStatus("Sedang Diproses");
        int selesai = hitungStatus("Selesai");

        HBox statistik = new HBox(
                15,
                buatKartuStatistik("Total Laporan", total, HIJAU_MUDA),
                buatKartuStatistik("Menunggu", menunggu, "#FFF2D9"),
                buatKartuStatistik("Diproses", diproses, "#E4ECFA"),
                buatKartuStatistik("Selesai", selesai, "#DFF3E7")
        );

        Label judulTabel = new Label("Riwayat Laporan");
        judulTabel.setFont(Font.font("Arial", 19));
        judulTabel.setTextFill(Color.web(HIJAU_TUA));

        TableView<LaporanSampah> tabel = buatTabelLaporan();

        VBox konten = new VBox(
                25,
                header,
                statistik,
                judulTabel,
                tabel
        );

        konten.setPadding(new Insets(30));
        konten.setStyle("-fx-background-color: " + LATAR + ";");

        VBox.setVgrow(tabel, Priority.ALWAYS);

        halaman.setCenter(konten);

        stage.setTitle("EcoCampus - Dashboard Mahasiswa");
        stage.setScene(new Scene(halaman, 1150, 720));
        stage.show();
    }

    // =========================
    // FORM LAPORAN MAHASISWA
    // =========================

    public void tampilkanFormLaporan() {

        BorderPane halaman = new BorderPane();
        halaman.setLeft(buatSidebarMahasiswa());

        Label judul = new Label("Buat Laporan Sampah");
        judul.setFont(Font.font("Arial", 25));
        judul.setTextFill(Color.web(HIJAU_TUA));

        Label keterangan = new Label(
                "Silakan isi informasi sampah yang ditemukan di lingkungan kampus."
        );
        keterangan.setWrapText(true);
        keterangan.setTextFill(Color.web(ABU));

        ComboBox<String> lokasi = new ComboBox<>(
                FXCollections.observableArrayList(
                        "Dekanat",
                        "Kimia",
                        "Biologi",
                        "Ilmu Komputer",
                        "Matematika",
                        "Fisika",
                        "Mipa Terpadu",
                        "Labolatorium Terpadu"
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
        deskripsi.setPromptText("Tuliskan deskripsi laporan...");
        deskripsi.setPrefRowCount(5);
        deskripsi.setWrapText(true);

        Label pesan = new Label();
        pesan.setTextFill(Color.web("#C0392B"));

        Button simpan = tombolUtama("Kirim Laporan");
        Button kembali = tombolSekunder("Kembali");

        simpan.setOnAction(e -> {

            if (lokasi.getValue() == null
                    || jenis.getValue() == null
                    || deskripsi.getText().isBlank()) {

                pesan.setText("Semua data laporan harus diisi!");
                return;
            }

            try {
                laporanController.buatLaporan(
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

            } catch (IllegalArgumentException ex) {
                pesan.setText(ex.getMessage());
            }
        });

        kembali.setOnAction(e -> tampilkanDashboardMahasiswa());

        VBox form = new VBox(
                12,
                judul,
                keterangan,
                new Label("Lokasi"),
                lokasi,
                new Label("Jenis Sampah"),
                jenis,
                new Label("Deskripsi"),
                deskripsi,
                pesan,
                new HBox(10, simpan, kembali)
        );

        form.setPadding(new Insets(30));
        form.setMaxWidth(650);
        form.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 15;"
        );

        VBox pembungkus = new VBox(form);
        pembungkus.setAlignment(Pos.TOP_CENTER);
        pembungkus.setPadding(new Insets(35));
        pembungkus.setStyle("-fx-background-color: " + LATAR + ";");

        halaman.setCenter(pembungkus);

        stage.setTitle("EcoCampus - Buat Laporan");
        stage.setScene(new Scene(halaman, 1150, 720));
        stage.show();
    }

    // =========================
    // RIWAYAT MAHASISWA
    // =========================

    public void tampilkanRiwayatMahasiswa() {

        BorderPane halaman = new BorderPane();
        halaman.setLeft(buatSidebarMahasiswa());

        Label judul = new Label("Riwayat Laporan Saya");
        judul.setFont(Font.font("Arial", 26));
        judul.setTextFill(Color.web(HIJAU_TUA));

        Label keterangan = new Label(
                "Semua laporan yang pernah kamu buat, termasuk laporan yang sudah selesai ditangani."
        );
        keterangan.setWrapText(true);
        keterangan.setTextFill(Color.web(ABU));

        // Mahasiswa tetap melihat semua laporan, termasuk status Selesai.
        TableView<LaporanSampah> tabel = buatTabelLaporan();

        VBox konten = new VBox(18, judul, keterangan, tabel);
        konten.setPadding(new Insets(30));
        konten.setStyle("-fx-background-color: " + LATAR + ";");
        VBox.setVgrow(tabel, Priority.ALWAYS);

        halaman.setCenter(konten);

        stage.setTitle("EcoCampus - Riwayat Laporan");
        stage.setScene(new Scene(halaman, 1200, 750));
        stage.show();
    }

    // =========================
    // DASHBOARD ADMIN
    // =========================

    public void tampilkanDashboardAdmin() {

        BorderPane halaman = new BorderPane();
        halaman.setLeft(buatSidebarAdmin());

        Label judul = new Label("Dashboard Admin");
        judul.setFont(Font.font("Arial", 26));
        judul.setTextFill(Color.web(HIJAU_TUA));

        Label sapaan = new Label(
                "Kelola dan pantau seluruh laporan sampah kampus."
        );
        sapaan.setTextFill(Color.web(ABU));

        HBox statistik = new HBox(
                15,
                buatKartuStatistik(
                        "Total Laporan",
                        laporanController.getDaftarLaporan().size(),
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
                        "Selesai",
                        hitungStatus("Selesai"),
                        "#DFF3E7"
                )
        );

        Label judulTabel = new Label("Seluruh Laporan Mahasiswa");
        judulTabel.setFont(Font.font("Arial", 19));
        judulTabel.setTextFill(Color.web(HIJAU_TUA));

        TableView<LaporanSampah> tabel = buatTabelLaporan();

        VBox konten = new VBox(
                22,
                judul,
                sapaan,
                statistik,
                judulTabel,
                tabel
        );

        konten.setPadding(new Insets(30));
        konten.setStyle("-fx-background-color: " + LATAR + ";");
        VBox.setVgrow(tabel, Priority.ALWAYS);

        halaman.setCenter(konten);

        stage.setTitle("EcoCampus - Dashboard Admin");
        stage.setScene(new Scene(halaman, 1200, 750));
        stage.show();
    }

    // =========================
    // HALAMAN UBAH STATUS LAPORAN
    // =========================

    public void tampilkanHalamanUbahStatus() {

        BorderPane halaman = new BorderPane();
        halaman.setLeft(buatSidebarAdmin());

        Label judul = new Label("Ubah Status Laporan");
        judul.setFont(Font.font("Arial", 26));
        judul.setTextFill(Color.web(HIJAU_TUA));

        Label keterangan = new Label(
                "Kelola laporan aktif dan lihat arsip laporan yang telah selesai ditangani."
        );
        keterangan.setTextFill(Color.web(ABU));
        keterangan.setWrapText(true);

        // TAB LAPORAN AKTIF
        TableView<LaporanSampah> tabelAktif = buatTabelLaporan();

        tabelAktif.setItems(
                FXCollections.observableArrayList(
                        laporanController.getDaftarLaporan().stream()
                                .filter(laporan ->
                                        !"Selesai".equals(laporan.getStatus()))
                                .collect(java.util.stream.Collectors.toList())
                )
        );

        ComboBox<String> pilihanStatus = new ComboBox<>(
                FXCollections.observableArrayList(
                        "Menunggu Penanganan",
                        "Sedang Diproses",
                        "Selesai"
                )
        );

        pilihanStatus.setPromptText("Pilih status baru");
        pilihanStatus.setPrefWidth(220);

        Label pesan = new Label();
        pesan.setWrapText(true);
        pesan.setTextFill(Color.web(HIJAU_TUA));

        Button simpan = tombolUtama("Simpan Perubahan");

        simpan.setOnAction(e -> {

            LaporanSampah laporan =
                    tabelAktif.getSelectionModel().getSelectedItem();

            if (laporan == null) {
                pesan.setText("Pilih laporan terlebih dahulu!");
                return;
            }

            if (pilihanStatus.getValue() == null) {
                pesan.setText("Pilih status baru terlebih dahulu!");
                return;
            }

            try {
                boolean berhasil = laporanController.ubahStatusLaporan(
                        laporan.getIdLaporan(),
                        pilihanStatus.getValue()
                );

                if (berhasil) {
                    tampilkanPesan(
                            Alert.AlertType.INFORMATION,
                            "Berhasil",
                            "Status laporan berhasil diperbarui."
                    );

                    tampilkanHalamanUbahStatus();
                } else {
                    pesan.setText(
                            "Laporan tidak ditemukan atau gagal diperbarui."
                    );
                }

            } catch (IllegalArgumentException ex) {
                pesan.setText(ex.getMessage());
            }
        });

        VBox isiAktif = new VBox(
                15,
                new Label("Daftar Laporan yang Belum Selesai"),
                tabelAktif,
                new Label("Pilih Status Baru"),
                pilihanStatus,
                simpan,
                pesan
        );

        isiAktif.setPadding(new Insets(15));
        VBox.setVgrow(tabelAktif, Priority.ALWAYS);

        Tab tabAktif = new Tab("Laporan Aktif", isiAktif);
        tabAktif.setClosable(false);

        // TAB ARSIP SELESAI
        TableView<LaporanSampah> tabelArsip = buatTabelLaporan();

        tabelArsip.setItems(
                FXCollections.observableArrayList(
                        laporanController.getDaftarLaporan().stream()
                                .filter(laporan ->
                                        "Selesai".equals(laporan.getStatus()))
                                .collect(java.util.stream.Collectors.toList())
                )
        );

        VBox isiArsip = new VBox(
                15,
                new Label("Arsip Laporan yang Sudah Selesai Ditangani"),
                tabelArsip
        );

        isiArsip.setPadding(new Insets(15));
        VBox.setVgrow(tabelArsip, Priority.ALWAYS);

        Tab tabArsip = new Tab("Arsip Selesai", isiArsip);
        tabArsip.setClosable(false);

        TabPane tabPane = new TabPane(tabAktif, tabArsip);

        VBox konten = new VBox(
                18,
                judul,
                keterangan,
                tabPane
        );

        konten.setPadding(new Insets(30));
        konten.setStyle("-fx-background-color: " + LATAR + ";");
        VBox.setVgrow(tabPane, Priority.ALWAYS);

        halaman.setCenter(konten);

        stage.setTitle("EcoCampus - Ubah Status Laporan");
        stage.setScene(new Scene(halaman, 1200, 750));
        stage.show();
    }

    // =========================
    // SIDEBAR MAHASISWA
    // =========================

    private VBox buatSidebarMahasiswa() {

        Label logo = new Label("🌿 EcoCampus");
        logo.setFont(Font.font("Arial", 22));
        logo.setTextFill(Color.WHITE);

        Button beranda = tombolMenu("⌂   Beranda");
        Button laporan = tombolMenu("＋   Buat Laporan");
        Button riwayat = tombolMenu("▤   Riwayat Laporan");
        Button logout = tombolMenu("⇥   Keluar");

        beranda.setOnAction(e -> tampilkanDashboardMahasiswa());
        laporan.setOnAction(e -> tampilkanFormLaporan());
        riwayat.setOnAction(e -> tampilkanRiwayatMahasiswa());
        logout.setOnAction(e -> tampilkanLogin());

        Region ruang = new Region();
        VBox.setVgrow(ruang, Priority.ALWAYS);

        VBox sidebar = new VBox(
                18,
                logo,
                new Separator(),
                beranda,
                laporan,
                riwayat,
                ruang,
                logout
        );

        sidebar.setPadding(new Insets(25, 18, 25, 18));
        sidebar.setPrefWidth(235);
        sidebar.setStyle("-fx-background-color: " + HIJAU_TUA + ";");

        return sidebar;
    }

    // =========================
    // SIDEBAR ADMIN
    // =========================

    private VBox buatSidebarAdmin() {

        Label logo = new Label("🌿 EcoCampus");
        logo.setFont(Font.font("Arial", 22));
        logo.setTextFill(Color.WHITE);

        Button beranda = tombolMenu("⌂   Dashboard");
        Button laporan = tombolMenu("▤   Semua Laporan");
        Button ubahStatus = tombolMenu("✎   Ubah Status Laporan");
        Button logout = tombolMenu("⇥   Keluar");

        beranda.setOnAction(e -> tampilkanDashboardAdmin());
        laporan.setOnAction(e -> tampilkanDashboardAdmin());
        ubahStatus.setOnAction(e -> tampilkanHalamanUbahStatus());
        logout.setOnAction(e -> tampilkanLogin());

        Region ruang = new Region();
        VBox.setVgrow(ruang, Priority.ALWAYS);

        VBox sidebar = new VBox(
                18,
                logo,
                new Separator(),
                beranda,
                laporan,
                ubahStatus,
                ruang,
                logout
        );

        sidebar.setPadding(new Insets(25, 18, 25, 18));
        sidebar.setPrefWidth(235);
        sidebar.setStyle("-fx-background-color: " + HIJAU_TUA + ";");

        return sidebar;
    }

    // =========================
    // TABEL LAPORAN
    // =========================

    private TableView<LaporanSampah> buatTabelLaporan() {

        TableView<LaporanSampah> tabel = new TableView<>();

        TableColumn<LaporanSampah, Integer> kolomId =
                new TableColumn<>("ID");

        kolomId.setCellValueFactory(
                new PropertyValueFactory<>("idLaporan")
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
                kolomLokasi,
                kolomJenis,
                kolomDeskripsi,
                kolomStatus
        );

        tabel.setItems(
                FXCollections.observableArrayList(
                        laporanController.getDaftarLaporan()
                )
        );

        tabel.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        tabel.setPrefHeight(350);

        return tabel;
    }

    // =========================
    // KARTU STATISTIK
    // =========================

    private VBox buatKartuStatistik(
            String judul,
            int angka,
            String warna) {

        Label labelJudul = new Label(judul);
        labelJudul.setTextFill(Color.web(ABU));
        labelJudul.setFont(Font.font("Arial", 13));

        Label labelAngka = new Label(String.valueOf(angka));
        labelAngka.setFont(Font.font("Arial", 27));
        labelAngka.setTextFill(Color.web(HIJAU_TUA));

        VBox kartu = new VBox(12, labelJudul, labelAngka);
        kartu.setPadding(new Insets(20));
        kartu.setMinWidth(130);
        kartu.setStyle(
                "-fx-background-color: " + warna + ";" +
                "-fx-background-radius: 12;"
        );

        HBox.setHgrow(kartu, Priority.ALWAYS);

        return kartu;
    }

    // =========================
    // HITUNG STATUS LAPORAN
    // =========================

    private int hitungStatus(String status) {

        int jumlah = 0;

        for (LaporanSampah laporan :
                laporanController.getDaftarLaporan()) {

            if (status.equals(laporan.getStatus())) {
                jumlah++;
            }
        }

        return jumlah;
    }

    // =========================
    // KOMPONEN TOMBOL
    // =========================

    private Button tombolUtama(String teks) {

        Button tombol = new Button(teks);
        tombol.setPrefHeight(40);
        tombol.setPadding(new Insets(10, 20, 10, 20));
        tombol.setStyle(
                "-fx-background-color: " + HIJAU_TUA + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
        );

        return tombol;
    }

    private Button tombolSekunder(String teks) {

        Button tombol = new Button(teks);
        tombol.setPrefHeight(40);
        tombol.setPadding(new Insets(10, 20, 10, 20));
        tombol.setStyle(
                "-fx-background-color: " + HIJAU_MUDA + ";" +
                "-fx-text-fill: " + HIJAU_TUA + ";" +
                "-fx-font-size: 13px;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
        );

        return tombol;
    }

    private Button tombolMenu(String teks) {

        Button tombol = new Button(teks);
        tombol.setMaxWidth(Double.MAX_VALUE);
        tombol.setAlignment(Pos.CENTER_LEFT);
        tombol.setPadding(new Insets(12, 15, 12, 15));
        tombol.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
        );

        return tombol;
    }

    private void aturInput(Control input) {

        input.setStyle(
                "-fx-background-color: #F7F9F7;" +
                "-fx-border-color: #DCE6DE;" +
                "-fx-border-radius: 7;" +
                "-fx-background-radius: 7;" +
                "-fx-padding: 10;"
        );
    }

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
}
