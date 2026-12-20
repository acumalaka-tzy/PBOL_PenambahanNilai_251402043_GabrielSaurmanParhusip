// Mendefinisikan kelas Soal3 untuk menghitung biaya parkir motor kampus milik Pak Joko
public class Soal3 {
    // Menetapkan tarif dasar untuk satu jam pertama parkir motor
    private static final int TARIF_JAM_PERTAMA = 3000;
    // Menetapkan tarif tambahan untuk setiap satu jam setelah jam pertama
    private static final int TARIF_JAM_BERIKUTNYA = 2000;
    // Menetapkan batas biaya maksimal parkir per hari agar tagihan tidak melebihi ketentuan
    private static final int TARIF_MAKSIMAL = 15000;

    // Menyediakan method hitungBiaya untuk menghitung tarif parkir berdasarkan durasi jam agar dapat dipanggil berulang tanpa duplikasi kode
    public static int hitungBiaya(int jam) {
        // Mengantisipasi durasi tidak valid (nol atau negatif) dengan mengembalikan biaya nol rupiah
        if (jam <= 0) {
            // Mengembalikan nol karena motor belum atau tidak terhitung parkir
            return 0;
        }

        // Menyiapkan variabel biaya awal sebelum memeriksa apakah durasi melebihi satu jam
        int biaya;
        // Memeriksa apakah motor hanya parkir selama satu jam pertama
        if (jam == 1) {
            // Menetapkan biaya sebesar tarif jam pertama tanpa tambahan biaya jam berikutnya
            biaya = TARIF_JAM_PERTAMA;
        // Menangani kondisi ketika motor parkir lebih dari satu jam
        } else {
            // Menghitung tarif jam pertama ditambah sisa jam yang dikalikan tarif jam berikutnya
            biaya = TARIF_JAM_PERTAMA + (jam - 1) * TARIF_JAM_BERIKUTNYA;
        }

        // Memeriksa apakah hasil perhitungan melebihi batas maksimal tarif harian Rp15.000
        if (biaya > TARIF_MAKSIMAL) {
            // Membatasi biaya agar tidak melampaui tarif maksimal per hari sesuai aturan kampus
            biaya = TARIF_MAKSIMAL;
        }

        // Mengembalikan biaya parkir final kepada pemanggil method
        return biaya;
    }

    // Menjadikan method main sebagai titik awal eksekusi program perhitungan parkir tiga motor
    public static void main(String[] args) {
        // Menyimpan durasi parkir ketiga motor (1 jam, 4 jam, dan 10 jam) dalam array agar pemrosesan tetap ringkas
        int[] durasiParkir = {1, 4, 10};
        // Menyiapkan akumulator total pendapatan harian dimulai dari nol rupiah
        int totalPendapatan = 0;

        // Mengulang pemanggilan method hitungBiaya untuk setiap motor tanpa menyalin ulang logika perhitungan
        for (int i = 0; i < durasiParkir.length; i++) {
            // Mengambil durasi parkir motor pada urutan saat ini
            int jam = durasiParkir[i];
            // Memanggil method hitungBiaya dengan parameter jam untuk memperoleh biaya parkir motor tersebut
            int biayaMotor = hitungBiaya(jam);
            // Menambahkan biaya parkir motor saat ini ke total pendapatan keseluruhan
            totalPendapatan += biayaMotor;

            // Membentuk label motor beserta durasi jamnya agar mudah diratakan saat dicetak
            String labelMotor = "Motor " + (i + 1) + " (" + jam + " jam)";
            // Menampilkan biaya parkir tiap motor dengan perataan kolom sesuai contoh keluaran
            System.out.printf("%-16s : Rp%d%n", labelMotor, biayaMotor);
        }

        // Menampilkan total pendapatan dari ketiga motor dengan perataan kolom yang konsisten
        System.out.printf("%-16s : Rp%d%n", "Total pendapatan", totalPendapatan);
    }
}
