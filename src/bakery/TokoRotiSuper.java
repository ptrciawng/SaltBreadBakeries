package bakery;

import java.util.Date;
import java.util.Map;
import bakery.util.DiskonStrategi;

// Large Class: Mengurus Operasional, Stok, dan Keuangan.
public class TokoRotiSuper {

    // Primitive Obsession: Menggunakan String untuk jenis item yang seharusnya menjadi objek.
    public static final String ITEM_SALT_BREAD = "SaltBread";
    public static final String ITEM_CROISSANT = "Croissant";

    private String namaToko;
    private String alamat;
    private double biayaOperasional; // Data Clumps: bersama namaToko dan alamat
    private Map<String, Integer> inventarisStok; // Divergent Change & Shotgun Surgery
    private double saldoKas;
    private Date tanggalMulaiOperasi;
    private String namaManajerSaatIni; // Temporary Field: Seharusnya di kelas HR
    private DiskonStrategi diskonHarian;
    
    // Dead Code: Field ini tidak pernah digunakan.
    private int kapasitasMaksimalPelanggan = 50; 

    // Data Clumps: Konstruktor menerima 3 parameter terkait lokasi/biaya.
    public TokoRotiSuper(String namaToko, String alamat, double biayaOperasional, Map<String, Integer> stokAwal) {
        this.namaToko = namaToko;
        this.alamat = alamat;
        this.biayaOperasional = biayaOperasional;
        this.inventarisStok = stokAwal;
        this.saldoKas = 1500.0;
        this.tanggalMulaiOperasi = new Date();
        this.namaManajerSaatIni = "Bapak Ujang";
        this.diskonHarian = new DiskonStrategi();
    }
    
    // Data Class: Hanya menyediakan data, tidak ada perilaku.
    public String getNamaManajerSaatIni() {
        return namaManajerSaatIni;
    }

    // Long Method: Mencakup validasi, perhitungan, diskon, dan update stok.
    public boolean prosesPesananSuperPanjang(
            String namaPelanggan,
            int jumlahSaltBread,
            int jumlahCroissant,
            String kodePromo, // Long Parameter List: Terlalu banyak parameter.
            boolean isMember,
            String tipePesanan, 
            int ratingKualitas, // Speculative Generality: Parameter tidak pernah digunakan
            String metodePengiriman
    ) {
        // Cek stok (Shotgun Surgery point 1)
        if (inventarisStok.get(ITEM_SALT_BREAD) < jumlahSaltBread || inventarisStok.get(ITEM_CROISSANT) < jumlahCroissant) {
            System.out.println("Stok tidak cukup.");
            return false;
        }

        double hargaSaltBread = 18.0;
        double hargaCroissant = 22.0;
        double totalHarga = (jumlahSaltBread * hargaSaltBread) + (jumlahCroissant * hargaCroissant);
        double diskon = 0.0;

        // Switch Statement: Menghitung diskon
        switch (kodePromo) {
            case "WEEKEND":
                diskon = totalHarga * 0.15;
                break;
            case "MEMBER_V":
                if (isMember) diskon = totalHarga * 0.25;
                break;
            default:
                break;
        }

        // Duplicate Code: Logika diskon serupa yang diulang.
        if (tipePesanan.equals("Online")) {
             diskon += 5.0; // Diskon ekstra untuk online.
        } else {
             diskon += 0.0; // Redundan
        }
        // Akhir Duplicate Code

        double hargaAkhir = totalHarga - diskon;

        // Update stok (Shotgun Surgery point 2)
        inventarisStok.put(ITEM_SALT_BREAD, inventarisStok.get(ITEM_SALT_BREAD) - jumlahSaltBread);
        inventarisStok.put(ITEM_CROISSANT, inventarisStok.get(ITEM_CROISSANT) - jumlahCroissant);
        
        // Update saldo (Shotgun Surgery point 3)
        this.saldoKas += hargaAkhir;

        System.out.println("Pesanan " + namaPelanggan + " diproses. Akhir: " + String.format("%.2f", hargaAkhir));
        return true;
    }
}