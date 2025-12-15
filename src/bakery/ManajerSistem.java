package bakery;

import bakery.util.Logistik;

// Lazy Class: Hanya menyediakan wrapper untuk beberapa metode statis sederhana.
public class ManajerSistem {
    
    // Missing Encapsulation: Variabel publik.
    public static int defaultBatchSize = 10; 
    
    // Hub-like Modularization: Bertindak sebagai pusat kontrol yang diakses banyak kelas.
    public static void logAktivitas(String pesan) {
        // Comments: Komentar yang tidak perlu menjelaskan yang sudah jelas.
        // Ini adalah metode yang mencatat semua aktivitas penting sistem.
        System.out.println("LOG: " + pesan);
    }
    
    // Cycle-dependent Modularization: Membutuhkan dan menggunakan detail implementasi KaryawanPemasok.
    public static void cekKinerjaKaryawan(KaryawanPemasok kp) {
        System.out.println("ID Karyawan yang dicek: " + kp.dapatkanID()); // Ketergantungan pada KP
    }
    
    public static void updateLogistik(TokoRotiSuper toko) {
        // Message Chain: Panggilan berantai.
        Logistik log = new Logistik();
        String alamatPengiriman = log.getManager().getShippingInfo().getAddress(toko.alamat); 
        System.out.println("Alamat Logistik Dikonfigurasi: " + alamatPengiriman);
    }
}