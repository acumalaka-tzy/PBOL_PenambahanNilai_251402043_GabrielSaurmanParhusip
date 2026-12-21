// Class untuk menghitung tarif parkir motor di kampus pakai method terpisah
public class Soal3 {
    // Simpan tarif jam pertama biar gampang disesuaikan kalau tarif parkir berubah
    private static final int TARIF_JAM_PERTAMA = 3000;
    // Simpan tarif per jam setelah jam pertama
    private static final int TARIF_JAM_BERIKUTNYA = 2000;
    // Batas maksimal biaya parkir dalam sehari supaya tagihan nggak bablas
    private static final int TARIF_MAKSIMAL = 15000;

    // Method untuk hitung biaya parkir berdasarkan lama jam supaya tinggal dipanggil ulang tanpa copy-paste rumus
    public static int hitungBiaya(int jam) {
        // Kalau jamnya 0 atau minus, anggap belum parkir jadi bayarnya 0
        if (jam <= 0) {
            // Langsung balikin 0 rupiah karena durasi parkir nggak valid
            return 0;
        }

        // Siapkan variabel penampung biaya sebelum dicek batas maksimalnya
        int biaya;
        // Kalau parkirnya cuma 1 jam, cukup kena tarif jam pertama aja
        if (jam == 1) {
            // Pakai tarif jam pertama tanpa tambahan biaya jam berikutnya
            biaya = TARIF_JAM_PERTAMA;
        // Kalau lebih dari 1 jam, jam pertama dihitung Rp3.000 dan sisanya Rp2.000 per jam
        } else {
            // Hitung tarif jam pertama ditambah sisa jam yang dikalikan tarif jam berikutnya
            biaya = TARIF_JAM_PERTAMA + (jam - 1) * TARIF_JAM_BERIKUTNYA;
        }

        // Cek apakah hasil hitungannya lewat dari batas maksimal Rp15.000 per hari
        if (biaya > TARIF_MAKSIMAL) {
            // Paksa biayanya mentok di Rp15.000 sesuai aturan maksimal parkir harian
            biaya = TARIF_MAKSIMAL;
        }

        // Kembalikan biaya parkir yang sudah final ke pemanggil method
        return biaya;
    }

    // Titik awal program dijalankan untuk menghitung parkir tiga motor
    public static void main(String[] args) {
        // Simpan durasi parkir ketiga motor (1 jam, 4 jam, dan 10 jam) di array biar bisa dipanggil lewat loop
        int[] durasiParkir = {1, 4, 10};
        // Siapkan variabel untuk menjumlahkan total pendapatan dari ketiga motor
        int totalPendapatan = 0;

        // Panggil method hitungBiaya berulang kali untuk tiap motor dengan jam yang berbeda-beda
        for (int i = 0; i < durasiParkir.length; i++) {
            // Ambil lama parkir motor ke-(i+1) dari array
            int jam = durasiParkir[i];
            // Hitung biaya parkir motor tersebut dengan memanggil method hitungBiaya
            int biayaMotor = hitungBiaya(jam);
            // Tambahkan biaya motor ini ke total pendapatan Pak Joko
            totalPendapatan += biayaMotor;

            // Susun teks label motor dan jamnya biar gampang dirapikan kolomnya
            String labelMotor = "Motor " + (i + 1) + " (" + jam + " jam)";
            // Cetak biaya parkir tiap motor dengan jarak titik dua yang sejajar
            System.out.printf("%-16s : Rp%d%n", labelMotor, biayaMotor);
        }

        // Cetak total pendapatan keseluruhan dengan perataan titik dua yang sama
        System.out.printf("%-16s : Rp%d%n", "Total pendapatan", totalPendapatan);
    }
}
