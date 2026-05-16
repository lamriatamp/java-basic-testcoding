package org.example;

public class FunctionTest {

    public static void main(String[] args) {
        System.out.println("=== SOAL 1: TOKO BUAH PAK BUDI ===\n");

        // TODO: Panggil function hitungTotalBelanja dengan 3 test case
        // Test case 1: Apel, 25000, 2.5
        hitungTotalBelanja("Apel", 25000, 2.5);

        // Test case 2: Jeruk, 20000, 3.0
        hitungTotalBelanja("Jeruk", 20000, 3.0);

        // Test case 3: Mangga, 30000, 1.5
        hitungTotalBelanja("Mangga", 30000, 1.5);
    }

    // TODO: Buat function hitungTotalBelanja di sini
    // Parameter: String namaBuah, int hargaPerKg, double beratKg
    // Return: double (total harga)
    public static double hitungTotalBelanja(String namaBuah, int hargaPerKg, double beratKg) {
        // Menghitung total harga
        double totalHarga = hargaPerKg * beratKg;

        // Mencetak output sesuai format yang diharapkan
        System.out.println("Buah: " + namaBuah);
        System.out.println("Harga per kg: Rp " + hargaPerKg);
        System.out.println("Berat: " + beratKg + " kg");
        System.out.println("-------------------------");
        System.out.println("Total: Rp " + totalHarga + "\n");

        // Mengembalikan nilai total harga
        return totalHarga;
    }
}