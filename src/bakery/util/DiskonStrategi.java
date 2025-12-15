package bakery.util;

// Unnecessary Abstraction: Kelas ini terlalu umum untuk logika diskon yang sederhana.
public class DiskonStrategi {
    public double hitungDiskon(String kode, double total) {
        if (kode.equals("DISKON_KUPON")) {
            return total * 0.10;
        }
        return 0.0;
    }
}