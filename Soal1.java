// Mengimpor kelas Scanner agar program dapat membaca input angka dari pengguna melalui terminal
import java.util.Scanner;

// Mendefinisikan kelas utama Soal1 sebagai wadah program kasir Warung Kopi Bu Sari
public class Soal1 {
    // Menetapkan harga satuan satu gelas kopi agar mudah diubah di satu tempat jika terjadi perubahan harga
    private static final int HARGA_KOPI = 5000;
    // Menetapkan harga satuan satu gelas teh agar perhitungan konsisten dan tidak memakai angka ajaib
    private static final int HARGA_TEH = 3000;
    // Menetapkan batas minimal total belanja untuk memperoleh potongan harga sebesar sepuluh persen
    private static final int BATAS_DISKON = 50000;
    // Menetapkan persentase diskon yang diberikan ketika total harga memenuhi syarat minimal
    private static final int PERSEN_DISKON = 10;

    // Menyediakan method pembantu untuk membaca jumlah gelas yang valid agar program tidak error saat input salah
    private static int bacaJumlahNonNegatif(Scanner input, String label) {
        // Mengulang permintaan input selama pengguna belum memasukkan bilangan bulat yang bernilai nol atau lebih
        while (true) {
            // Menampilkan label input tanpa baris baru agar angka yang diketik pengguna sejajar dengan pertanyaan
            System.out.print(label);
            // Memeriksa apakah masukan berikutnya berupa bilangan bulat agar tidak terjadi InputMismatchException
            if (!input.hasNextInt()) {
                // Memberi tahu pengguna bahwa masukan harus berupa angka bulat agar mereka dapat memperbaikinya
                System.out.println("Input tidak valid. Masukkan bilangan bulat (>= 0).");
                // Membuang token masukan yang salah dari buffer Scanner agar perulangan tidak membaca input yang sama terus-menerus
                input.next();
                // Melanjutkan ke iterasi berikutnya untuk meminta masukan ulang dari pengguna
                continue;
            }
            // Membaca bilangan bulat dari pengguna setelah dipastikan format angkanya valid
            int jumlah = input.nextInt();
            // Memastikan jumlah gelas tidak bernilai negatif karena pembelian barang tidak mungkin kurang dari nol
            if (jumlah < 0) {
                // Menampilkan peringatan bahwa jumlah pesanan minimal nol agar perhitungan tetap masuk akal
                System.out.println("Jumlah tidak boleh negatif. Masukkan angka >= 0.");
                // Mengulang permintaan input karena angka yang dimasukkan bernilai negatif
                continue;
            }
            // Mengembalikan jumlah gelas yang sudah tervalidasi ke pemanggil method
            return jumlah;
        }
    }

    // Menyediakan method untuk menghitung nominal diskon berdasarkan aturan minimal belanja Warung Kopi Bu Sari
    private static int hitungDiskon(int totalHarga) {
        // Memeriksa apakah total harga mencapai atau melebihi batas minimal Rp50.000 untuk mendapatkan diskon
        if (totalHarga >= BATAS_DISKON) {
            // Mengembalikan potongan sebesar 10 persen dari total harga sebagai hak diskon pembeli
            return totalHarga * PERSEN_DISKON / 100;
        // Menangani kondisi ketika total belanja kurang dari batas minimal sehingga tidak berhak mendapat diskon
        } else {
            // Mengembalikan nol rupiah karena syarat minimal transaksi untuk diskon belum terpenuhi
            return 0;
        }
    }

    // Menjadikan method main sebagai titik awal eksekusi program kasir sederhana
    public static void main(String[] args) {
        // Membuat objek Scanner yang terhubung ke keyboard untuk menerima jumlah pesanan dari pengguna
        Scanner input = new Scanner(System.in);

        // Meminta dan memvalidasi jumlah kopi yang dibeli pengguna
        int jumlahKopi = bacaJumlahNonNegatif(input, "Jumlah kopi : ");
        // Meminta dan memvalidasi jumlah teh yang dibeli pengguna dengan spasi sejajar format keluaran
        int jumlahTeh = bacaJumlahNonNegatif(input, "Jumlah teh  : ");

        // Menghitung total harga sebelum diskon dengan menjumlahkan subtotal kopi dan subtotal teh
        int totalHarga = (jumlahKopi * HARGA_KOPI) + (jumlahTeh * HARGA_TEH);
        // Menghitung nominal diskon menggunakan method hitungDiskon sesuai aturan minimal Rp50.000
        int diskon = hitungDiskon(totalHarga);
        // Mengurangi total harga dengan diskon untuk memperoleh nominal akhir yang harus dibayar pembeli
        int totalBayar = totalHarga - diskon;

        // Menampilkan total harga sebelum potongan agar pembeli mengetahui nilai asli pesanannya
        System.out.println("Total harga : Rp" + totalHarga);
        // Menampilkan nominal diskon dengan perataan titik dua yang rapi sesuai contoh keluaran
        System.out.println("Diskon      : Rp" + diskon);
        // Menampilkan total akhir yang harus dibayar setelah dikurangi diskon
        System.out.println("Total bayar : Rp" + totalBayar);

        // Menutup objek Scanner setelah seluruh input selesai dibaca untuk membebaskan sumber daya sistem
        input.close();
    }
}
