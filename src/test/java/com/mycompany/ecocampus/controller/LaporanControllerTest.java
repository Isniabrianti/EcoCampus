//package com.mycompany.ecocampus.controller;
//
//import com.mycompany.ecocampus.model.LaporanSampah;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class LaporanControllerTest {
//
//    private LaporanController controller;
//
//    @BeforeEach
//    void setUp() {
//        controller = new LaporanController();
//    }
//
//    // 1. Menguji pembuatan laporan dengan data valid
//    @Test
//    void testBuatLaporanValid() {
//        LaporanSampah laporan = controller.buatLaporan(
//                "Dekanat", "Plastik", "Sampah plastik"
//        );
//
//        assertNotNull(laporan);
//        assertEquals(1, laporan.getIdLaporan());
//        assertEquals("Menunggu Penanganan", laporan.getStatus());
//    }
//
//    // 2. Menguji lokasi kosong
//    @Test
//    void testBuatLaporanLokasiKosong() {
//        assertThrows(IllegalArgumentException.class, () ->
//                controller.buatLaporan("", "Plastik", "Deskripsi")
//        );
//    }
//
//    // 3. Menguji jenis sampah kosong
//    @Test
//    void testBuatLaporanJenisKosong() {
//        assertThrows(IllegalArgumentException.class, () ->
//                controller.buatLaporan("Dekanat", "", "Deskripsi")
//        );
//    }
//
//    // 4. Menguji deskripsi kosong
//    @Test
//    void testBuatLaporanDeskripsiKosong() {
//        assertThrows(IllegalArgumentException.class, () ->
//                controller.buatLaporan("Dekanat", "Plastik", "")
//        );
//    }
//
//    // 5. Menguji data laporan yang bernilai null
//    @Test
//    void testBuatLaporanDataNull() {
//        assertThrows(IllegalArgumentException.class, () ->
//                controller.buatLaporan(null, "Plastik", "Deskripsi")
//        );
//    }
//
//    // 6. Menguji ID laporan bertambah secara berurutan
//    @Test
//    void testNomorLaporanBerurutan() {
//        LaporanSampah laporan1 = controller.buatLaporan(
//                "Dekanat", "Plastik", "Deskripsi pertama"
//        );
//
//        LaporanSampah laporan2 = controller.buatLaporan(
//                "Biologi", "Organik", "Deskripsi kedua"
//        );
//
//        assertEquals(1, laporan1.getIdLaporan());
//        assertEquals(2, laporan2.getIdLaporan());
//    }
//
//    // 7. Menguji pengambilan seluruh laporan
//    @Test
//    void testGetDaftarLaporan() {
//        controller.buatLaporan("Dekanat", "Plastik", "Deskripsi pertama");
//        controller.buatLaporan("Biologi", "Organik", "Deskripsi kedua");
//
//        assertEquals(2, controller.getDaftarLaporan().size());
//    }
//
//    // 8. Menguji perubahan status laporan
//    @Test
//    void testUbahStatusLaporanBerhasil() {
//        controller.buatLaporan("Dekanat", "Plastik", "Deskripsi");
//
//        boolean hasil = controller.ubahStatusLaporan(
//                1, "Sedang Diproses"
//        );
//
//        assertTrue(hasil);
//        assertEquals(
//                "Sedang Diproses",
//                controller.getDaftarLaporan().get(0).getStatus()
//        );
//    }
//
//    // 9. Menguji perubahan status dengan ID yang tidak ditemukan
//    @Test
//    void testUbahStatusIdTidakDitemukan() {
//        boolean hasil = controller.ubahStatusLaporan(
//                99, "Selesai"
//        );
//
//        assertFalse(hasil);
//    }
//
//    // 10. Menguji perubahan dengan status tidak valid
//    @Test
//    void testUbahStatusTidakValid() {
//        assertThrows(IllegalArgumentException.class, () ->
//                controller.ubahStatusLaporan(1, "Ditolak")
//        );
//    }
//
//    // 11. Menguji perubahan dengan status null
//    @Test
//    void testUbahStatusNull() {
//        assertThrows(IllegalArgumentException.class, () ->
//                controller.ubahStatusLaporan(1, null)
//        );
//    }
//}
