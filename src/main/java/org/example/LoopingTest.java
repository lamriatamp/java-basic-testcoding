package org.example;

public class LoopingTest {
    public static void main(String[] args) {
        System.out.println("=== SOAL 2: KASIR MINIMARKET ===");
        System.out.println("Menghitung total penjualan hari ini...\n");

        int[] transaksi = {45000, 75000, 30000, 120000, 55000};

        // Inisialisasi variabel untuk menyimpan total
        int totalPenjualan = 0;
        int jumlahTransaksi = transaksi.length;

        // TODO: Buat for loop di sini
        for (int i = 0; i < jumlahTransaksi; i++) {
            // 1. Menampilkan setiap transaksi
            // Menggunakan (i + 1) karena index array dimulai dari 0
            System.out.println("Transaksi #" + (i + 1) + ": Rp " + transaksi[i]);

            // 2. Hitung total semua transaksi
            totalPenjualan += transaksi[i];
        }

        // 3. Hitung rata-rata transaksi
        // Di-cast ke (double) agar hasil pembagian lebih presisi jika ada desimal
        double rataRata = (double) totalPenjualan / jumlahTransaksi;

        // 4. Tampilkan total, jumlah transaksi, dan rata-rata
        System.out.println("\n===========================");
        System.out.println("Total Penjualan: Rp " + totalPenjualan);
        System.out.println("Jumlah Transaksi: " + jumlahTransaksi);

        // Menampilkan rata-rata (karena diminta di TODO, meskipun terpotong di gambar output)
        System.out.println("Rata-rata: Rp " + rataRata);
    }
}
