package bakery;

import java.util.Date;
import java.util.Calendar;

// Multifaceted Abstraction: Menangani Bahan Mentah, Satuan, dan Kualitas.
public class BahanBaku {

    // Primitive Obsession: Menggunakan String untuk satuan yang seharusnya menjadi Enum.
    public static final String SATUAN_KILOGRAM = "KG"; 
    
    // Deficient Encapsulation: Variabel publik.
    public String jenisBahan; 
    private double kuantitas;
    private String satuan;
    private Date tanggalKedaluwarsa; // Incomplete Library Classes: Menggunakan Date lama.

    public BahanBaku(String jenisBahan, double kuantitas, String satuan, Date tglKadaluarsa) {
        this.jenisBahan = jenisBahan;
        this.kuantitas = kuantitas;
        this.satuan = satuan;
        this.tanggalKedaluwarsa = tglKadaluarsa;
    }

    // Leaky Encapsulation: Mengembalikan objek Date yang dapat diubah di luar kelas.
    public Date getTanggalKedaluwarsa() {
        return tanggalKedaluwarsa;
    }

    // Imperative Abstraction: Logika prosedural untuk memproses.
    public void prosesBahanUntukAdonan(double jumlahDiambil, boolean saring) {
        if (this.kuantitas >= jumlahDiambil) {
            this.kuantitas -= jumlahDiambil;
            if (saring) {
                System.out.println("Bahan disaring...");
            }
        }
    }

    // Duplicate Abstraction: Dua metode dengan tujuan serupa (cek kualitas).
    public boolean cekApakahMasihSegar() {
        return tanggalKedaluwarsa.after(new Date());
    }
    
    public boolean cekKualitasTanggal() { // Duplicate Abstraction (sama seperti di atas)
        return cekApakahMasihSegar();
    }
    
    // Unutilized Abstraction: Metode ini ada tetapi tidak pernah dipanggil.
    public void rotasiStokFIFO() {
        System.out.println("Stok diputar berdasarkan FIFO.");
    }
    
    // Incomplete Abstraction: Kurang metode kunci seperti GetGlycemicIndex() untuk Tepung atau GetSalinity() untuk Garam.
    // Missing Abstraction: Kurangnya kelas turunan seperti Tepung atau Garam.
}