package org.example;


public class IfElseTest {

    public static void main(String[] args) {
        System.out.println("=== SOAL 3: SISTEM PARKIR MALL ===\n");

        // TODO: Test dengan 4 test case
        hitungBiayaParkir("Motor", 3);
        hitungBiayaParkir("Mobil", 5);
        hitungBiayaParkir("Truk", 2);
        hitungBiayaParkir("Sepeda", 1);
    }

    // Method pembantu agar tidak mengulang kode if-else 4 kali
    public static void hitungBiayaParkir(String jenisKendaraan, int lamaParkir) {
        System.out.println("Jenis Kendaraan: " + jenisKendaraan);
        System.out.println("Lama Parkir: " + lamaParkir + " jam\n");

        int tarifPertama = 0;
        int tarifBerikutnya = 0;
        boolean isValid = true;

        // TODO: Buat if-else statement di sini
        if (jenisKendaraan.equalsIgnoreCase("Motor")) {
            tarifPertama = 2000;
            tarifBerikutnya = 1000;
        } else if (jenisKendaraan.equalsIgnoreCase("Mobil")) {
            tarifPertama = 5000;
            tarifBerikutnya = 2000;
        } else if (jenisKendaraan.equalsIgnoreCase("Truk")) {
            tarifPertama = 10000;
            tarifBerikutnya = 3000;
        } else {
            isValid = false; // Untuk kendaraan lainnya seperti Sepeda
        }

        // Menampilkan output perhitungan jika kendaraan valid
        if (isValid) {
            System.out.println("Perhitungan:");
            System.out.println("- Jam pertama: Rp " + tarifPertama);

            int totalBiaya = tarifPertama;

            // Jika parkir lebih dari 1 jam, hitung biaya tambahannya
            if (lamaParkir > 1) {
                int sisaJam = lamaParkir - 1;
                int biayaTambahan = sisaJam * tarifBerikutnya;
                System.out.println("- " + sisaJam + " jam berikutnya: Rp " + biayaTambahan);
                totalBiaya += biayaTambahan;
            }

            System.out.println("-------------------------");
            System.out.println("Total Biaya: Rp " + totalBiaya + "\n");
        } else {
            // Output jika kendaraan tidak masuk kriteria (contoh: Sepeda)
            System.out.println("Kendaraan tidak valid\n");
        }
    }
}