package bakery;

// Missing Hierarchy: Seharusnya ada abstract class Karyawan.
// Refused Bequest: Mewarisi TokoRotiSuper tetapi hanya perlu sebagian kecil info (smell yang salah).
public class KaryawanPemasok extends TokoRotiSuper { // Speculative Hierarchy: Diwarisi tanpa alasan kuat.

    private String idKaryawan;
    private String vendorSpesialisasi;
    
    // Parallel Inheritance Hierarchies: Jika ada Vendor class yang paralel dengan Karyawan.
    // (Diilustrasikan oleh ketergantungan pada PemasokA.java)

    public KaryawanPemasok(String nama, String alamat, double biaya) {
        super(nama, alamat, biaya, null);
        this.idKaryawan = "KP-" + System.currentTimeMillis();
        this.vendorSpesialisasi = "Tepung Jaya";
    }

    // Feature Envy: Terlalu bergantung pada PemasokA.
    // Inappropriate Intimacy: Memanggil detail implementasi PemasokA.
    public void pesanStokViaPemasok(PemasokA pemasok) { 
        if (pemasok.isPemasokAktif()) { // Mengakses detail pemasok (Inappropriate Intimacy)
            pemasok.kirimPesanan(this.getNamaToko(), this.alamat, "Tepung", 50.0);
        }
    }

    // Middle Man: Metode ini hanya mendelegasikan panggilan.
    public double dapatkanHargaSaltBread(PricerRoti pricer) {
        return pricer.getHarga(TokoRotiSuper.ITEM_SALT_BREAD);
    }
    
    // Unfactored Hierarchy: Metode ini seharusnya di kelas Karyawan base.
    public String dapatkanID() {
        return this.idKaryawan;
    }
    
    // Wide Hierarchy: Jika kelas ini memiliki puluhan metode utilitas yang tidak berhubungan (diilustrasikan secara konseptual).
}

// Alternative Classes with Different Interfaces:
// Pemasok A dan Pemasok B melakukan hal yang sama tetapi dengan metode yang berbeda.
class PemasokA {
    public boolean isPemasokAktif() { return true; }
    public void kirimPesanan(String namaToko, String alamatToko, String item, double qty) {
        System.out.println("Pemasok A: Mengirim " + item);
    }
}

class PemasokB {
    public boolean checkStatus() { return true; }
    public void placeOrder(String toko, double jumlah, String bahan) {
        System.out.println("Pemasok B: Order ditaruh untuk " + bahan);
    }
}

// Digunakan untuk Middle Man
class PricerRoti {
    public double getHarga(String item) {
        if (item.equals(TokoRotiSuper.ITEM_SALT_BREAD)) return 18.0;
        return 0.0;
    }
}