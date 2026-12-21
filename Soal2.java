// Class untuk menghitung rata-rata, nilai tertinggi/terendah, dan kelulusan kuis Andi
public class Soal2 {
    // Simpan batas minimal nilai rata-rata lulus biar aturan kelulusan jelas di satu tempat
    private static final double BATAS_LULUS = 70.0;

    // Titik awal program pengolahan nilai kuis dijalankan
    public static void main(String[] args) {
        // Masukkan kelima nilai kuis Andi ke dalam array supaya gampang dihitung pakai loop
        int[] daftarNilai = {70, 85, 90, 60, 75};

        // Jaga-jaga kalau array kosong biar nanti nggak error waktu dibagi atau ambil indeks ke-0
        if (daftarNilai.length == 0) {
            // Kasih info kalau datanya memang masih kosong
            System.out.println("Data nilai kuis masih kosong.");
            // Hentikan program lebih awal karena nggak ada nilai yang bisa dihitung
            return;
        }

        // Siapkan penampung jumlah seluruh nilai mulai dari 0 sebelum ditotal di loop
        int totalNilai = 0;
        // Anggap nilai pertama sebagai nilai tertinggi sementara buat bahan pembanding
        int nilaiTertinggi = daftarNilai[0];
        // Anggap nilai pertama juga sebagai nilai terendah sementara biar dicek semua nantinya
        int nilaiTerendah = daftarNilai[0];

        // Cek isi array satu per satu pakai for untuk menjumlahkan nilai sekaligus cari nilai paling besar & kecil
        for (int i = 0; i < daftarNilai.length; i++) {
            // Ambil nilai di posisi ke-i supaya nggak perlu nulis daftarNilai[i] berulang kali
            int nilaiSaatIni = daftarNilai[i];
            // Tambahkan nilai sekarang ke total keseluruhan
            totalNilai += nilaiSaatIni;

            // Kalau nilai sekarang lebih tinggi dari rekor sementara, ganti rekor tertingginya
            if (nilaiSaatIni > nilaiTertinggi) {
                // Simpan nilai baru sebagai nilai tertinggi sementara
                nilaiTertinggi = nilaiSaatIni;
            }

            // Kalau nilai sekarang lebih kecil dari rekor sementara, ganti rekor terendahnya
            if (nilaiSaatIni < nilaiTerendah) {
                // Simpan nilai baru sebagai nilai terendah sementara
                nilaiTerendah = nilaiSaatIni;
            }
        }

        // Ubah totalNilai jadi double sebelum dibagi panjang array biar hasil koma tetap muncul (misal 76.0)
        double rataRata = (double) totalNilai / daftarNilai.length;
        // Siapkan variabel teks untuk nampung status lulus atau remedial
        String status;

        // Cek apakah rata-rata Andi minimal 70 supaya tahu dia lulus atau nggak
        if (rataRata >= BATAS_LULUS) {
            // Isi status Lulus karena nilai rata-ratanya sudah memenuhi batas minimal
            status = "Lulus";
        // Kalau rata-rata kurang dari 70, berarti belum memenuhi syarat lulus
        } else {
            // Isi status Remedial karena Andi harus mengulang/perbaikan
            status = "Remedial";
        }

        // Cetak rata-rata nilai kuis sesuai format contoh
        System.out.println("Rata-rata      : " + rataRata);
        // Cetak nilai tertinggi yang didapat Andi
        System.out.println("Nilai tertinggi: " + nilaiTertinggi);
        // Cetak nilai terendah yang didapat Andi
        System.out.println("Nilai terendah : " + nilaiTerendah);
        // Cetak hasil akhir status kelulusan Andi
        System.out.println("Status         : " + status);
    }
}
