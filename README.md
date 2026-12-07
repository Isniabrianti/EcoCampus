# EcoCampus

**EcoCampus** merupakan aplikasi berbasis JavaFX yang digunakan untuk membantu proses pelaporan dan pengelolaan sampah di lingkungan fakultas.

Aplikasi ini dikembangkan sebagai penerapan konsep **Smart Environment**, yaitu pemanfaatan teknologi informasi untuk mendukung pengelolaan lingkungan kampus yang lebih baik.

## Latar Belakang

Permasalahan sampah di lingkungan kampus masih sering ditemukan, seperti sampah plastik, kertas, dan sampah organik yang belum dikelola dengan optimal.
EcoCampus hadir sebagai sarana bagi mahasiswa untuk melaporkan permasalahan sampah, serta membantu admin dalam memantau dan mengelola laporan tersebut.

## Tujuan

- Mempermudah mahasiswa dalam melaporkan permasalahan sampah.
- Membantu admin memantau laporan sampah.
- Memudahkan proses pembaruan status penanganan laporan.
- Mendukung terciptanya lingkungan kampus yang lebih bersih.

## Fitur Aplikasi

### Mahasiswa

- Login sebagai mahasiswa.
- Membuat laporan sampah.
- Memilih lokasi laporan.
- Memilih jenis sampah.
- Melihat daftar dan status laporan.

### Admin

- Login sebagai admin.
- Melihat seluruh laporan sampah.
- Memantau laporan yang masuk.
- Mengubah status penanganan laporan.

## Teknologi yang Digunakan

- Java
- JavaFX
- Maven
- JUnit 5
- Apache NetBeans IDE

## Struktur Project

```text
EcoCampus/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/
    │       └── com/mycompany/ecocampus/
    │           ├── controller/
    │           │   ├── LoginController.java
    │           │   └── LaporanController.java
    │           ├── model/
    │           │   ├── Admin.java
    │           │   ├── Mahasiswa.java
    │           │   ├── Pengguna.java
    │           │   └── LaporanSampah.java
    │           └── view/
    │               ├── EcoCampusApp.java
    │               └── EcoCampusGUI.java
    └── test/
        └── java/
            └── com/mycompany/ecocampus/controller/
                └── LaporanControllerTest.java
```

## Cara Menjalankan Aplikasi

1. Pastikan Java JDK dan Apache NetBeans sudah terpasang.
2. Buka project EcoCampus melalui Apache NetBeans.
3. Tunggu hingga dependency Maven selesai dimuat.
4. Jalankan class `EcoCampusApp.java`.
5. Login menggunakan akun mahasiswa atau admin.

## Akun Login

### Mahasiswa

- Username: `isnimhs`
- Password: `2006`

### Admin

- Username: `admin`
- Password: `12345678`

## Pengujian

Pengujian aplikasi dilakukan menggunakan JUnit 5 pada class `LaporanControllerTest`.

Pengujian mencakup:

- Pembuatan laporan.
- Validasi data laporan.
- Penomoran ID laporan.
- Pengambilan daftar laporan.
- Perubahan status laporan.
- Penanganan data tidak valid.

## Dokumentasi

Dokumentasi kode dibuat menggunakan Javadoc untuk menjelaskan fungsi class, constructor, dan method pada bagian model dan controller.

## Pengembang

**Isni Abrianti**

Project ini dikembangkan untuk memenuhi tugas akhir mata kuliah Pemrograman Berorientasi Objek (PBO).
