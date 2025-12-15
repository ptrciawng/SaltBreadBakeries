package bakery;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import bakery.util.DiskonStrategi;

public class TokoRotiMain {
    public static void main(String[] args) {
        
        // Data Clumps & Primitive Obsession
        Map<String, Integer> stokAwal = new HashMap<>();
        stokAwal.put(TokoRotiSuper.ITEM_SALT_BREAD, 100);
        stokAwal.put(TokoRotiSuper.ITEM_CROISSANT, 50);
        TokoRotiSuper toko = new TokoRotiSuper("Roti Gila Asin", "Jalan Baking Soda No. 5", 600.0, stokAwal);
        
        // Leaky Encapsulation
        BahanBaku garam = new BahanBaku("Garam Laut", 50.0, BahanBaku.SATUAN_KILOGRAM, new Date());
        garam.getTanggalKedaluwarsa().setTime(garam.getTanggalKedaluwarsa().getTime() - (365L * 24 * 60 * 60 * 1000)); // Mengubah tanggal kadaluarsa

        System.out.println("Tanggal Kadaluarsa Garam Bocor: " + garam.getTanggalKedaluwarsa());
        
        // Long Parameter List & Long Method
        toko.prosesPesananSuperPanjang(
                "Ibu Ani", 
                10, 
                5, 
                "MEMBER_V", 
                true, 
                "Online", 
                5, // Speculative Generality
                "Gojek"
        );
        
        // Feature Envy & Inappropriate Intimacy
        KaryawanPemasok kp = new KaryawanPemasok("Andi", "Jalan Baking Soda No. 5", 600.0);
        PemasokA pemasok = new PemasokA();
        kp.pesanStokViaPemasok(pemasok);

        // Middle Man & Lazy Class
        PricerRoti pricer = new PricerRoti();
        System.out.println("Harga Salt Bread via Karyawan: " + kp.dapatkanHargaSaltBread(pricer));
        ManajerSistem.logAktivitas("Pesanan telah selesai diproses.");

        // Message Chain
        ManajerSistem.updateLogistik(toko);

        // Deficient Encapsulation
        garam.jenisBahan = "Garam Dapur Murah"; // Akses langsung ke field publik

        // Cycle-dependent Modularization
        ManajerSistem.cekKinerjaKaryawan(kp);

        // Dead Code tidak dipanggil (e.g., toko.kapasitasMaksimalPelanggan tidak diakses)
    }
}