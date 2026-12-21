// Pakai Scanner supaya program bisa baca input jumlah pesanan dari keyboard
import java.util.Scanner;

// Class utama untuk program kasir sederhana Warung Kopi Bu Sari
public class Soal1 {
    // Simpan harga segelas kopi di sini biar gampang diubah kalau nanti harganya ganti
    private static final int HARGA_KOPI = 5000;
    // Simpan harga segelas teh supaya perhitungannya rapi dan nggak pakai angka mentah
    private static final int HARGA_TEH = 3000;
    // Batas minimal total belanja supaya pembeli bisa dapat potongan harga
    private static final int BATAS_DISKON = 50000;
    // Besar persen diskon yang dikasih kalau total belanja memenuhi syarat
    private static final int PERSEN_DISKON = 10;

    // Method bantu buat minta input jumlah gelas sampai valid dan nggak minus
    private static int bacaJumlahNonNegatif(Scanner input, String label) {
        // Ulang terus sampai user memasukkan angka bulat yang benar (0 atau lebih)
        while (true) {
            // Cetak label pertanyaan tanpa pindah baris biar input user sejajar di sampingnya
            System.out.print(label);
            // Cek dulu apakah inputnya angka bulat supaya program nggak error kalau user salah ketik huruf
            if (!input.hasNextInt()) {
                // Kasih tahu user kalau input harus berupa angka bulat biar bisa diperbaiki
                System.out.println("Input tidak valid. Masukkan bilangan bulat (>= 0).");
                // Buang input yang salah dari Scanner supaya loop nggak baca tulisan yang sama terus
                input.next();
                // Lompat ke ulangan berikutnya untuk minta input lagi
                continue;
            }
            // Ambil angka bulat yang sudah dipastikan aman dibaca
            int jumlah = input.nextInt();
            // Cek jangan sampai jumlah pesanan minus karena orang nggak mungkin beli gelas negatif
            if (jumlah < 0) {
                // Ingatkan user buat masukin angka 0 atau lebih
                System.out.println("Jumlah tidak boleh negatif. Masukkan angka >= 0.");
                // Ulangi input karena angkanya masih minus
                continue;
            }
            // Kirim balik jumlah gelas yang sudah valid ke pemanggil
            return jumlah;
        }
    }

    // Method untuk hitung berapa potongan diskon berdasarkan total belanja
    private static int hitungDiskon(int totalHarga) {
        // Kalau total belanja udah nyampe Rp50.000 atau lebih, kasih diskon 10%
        if (totalHarga >= BATAS_DISKON) {
            // Hitung nominal potongan 10% dari total harga
            return totalHarga * PERSEN_DISKON / 100;
        // Kalau total belanja masih di bawah Rp50.000, nggak ada potongan
        } else {
            // Balikin 0 karena belum memenuhi syarat minimal diskon
            return 0;
        }
    }

    // Titik awal program kasir mulai dijalankan
    public static void main(String[] args) {
        // Siapkan Scanner untuk baca input dari terminal
        Scanner input = new Scanner(System.in);

        // Minta jumlah kopi yang dibeli dan pastikan inputnya valid
        int jumlahKopi = bacaJumlahNonNegatif(input, "Jumlah kopi : ");
        // Minta jumlah teh yang dibeli dengan spasi sejajar format output
        int jumlahTeh = bacaJumlahNonNegatif(input, "Jumlah teh  : ");

        // Hitung total belanja awal dari jumlah kopi dan teh dikali harga masing-masing
        int totalHarga = (jumlahKopi * HARGA_KOPI) + (jumlahTeh * HARGA_TEH);
        // Cek apakah belanjaan dapat diskon atau nggak lewat method hitungDiskon
        int diskon = hitungDiskon(totalHarga);
        // Kurangi total harga dengan diskon buat dapat uang yang harus dibayar pembeli
        int totalBayar = totalHarga - diskon;

        // Tampilkan total harga sebelum dipotong diskon
        System.out.println("Total harga : Rp" + totalHarga);
        // Tampilkan besar diskon yang didapat pembeli
        System.out.println("Diskon      : Rp" + diskon);
        // Tampilkan total akhir yang harus dibayar
        System.out.println("Total bayar : Rp" + totalBayar);

        // Tutup Scanner setelah selesai dipakai biar nggak boros resource
        input.close();
    }
}
