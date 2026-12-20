// Mendefinisikan kelas Soal2 untuk menghitung statistik dan kelulusan nilai kuis Andi
public class Soal2 {
    // Menetapkan batas minimal rata-rata kelulusan agar aturan penilaian mudah dipahami dan dikelola
    private static final double BATAS_LULUS = 70.0;

    // Menjadikan method main sebagai titik awal eksekusi program pengolahan nilai kuis
    public static void main(String[] args) {
        // Menyimpan kelima nilai kuis Andi ke dalam array agar seluruh data dapat diproses secara terstruktur
        int[] daftarNilai = {70, 85, 90, 60, 75};

        // Memastikan array nilai tidak kosong untuk mencegah kesalahan indeks maupun pembagian dengan nol
        if (daftarNilai.length == 0) {
            // Menampilkan pesan informasi apabila belum ada data nilai yang dimasukkan ke dalam array
            System.out.println("Data nilai kuis masih kosong.");
            // Menghentikan eksekusi program lebih awal karena tidak ada data yang dapat dihitung
            return;
        }

        // Menyiapkan penampung jumlah keseluruhan nilai dimulai dari nol sebelum dijumlahkan di dalam perulangan
        int totalNilai = 0;
        // Menginisialisasi nilai tertinggi dengan elemen pertama sebagai acuan awal perbandingan
        int nilaiTertinggi = daftarNilai[0];
        // Menginisialisasi nilai terendah dengan elemen pertama agar perbandingan mencakup seluruh isi array
        int nilaiTerendah = daftarNilai[0];

        // Menelusuri setiap elemen array menggunakan perulangan for untuk menghitung total serta mencari nilai ekstrem
        for (int i = 0; i < daftarNilai.length; i++) {
            // Mengambil nilai kuis pada indeks saat ini agar lebih ringkas digunakan pada langkah berikutnya
            int nilaiSaatIni = daftarNilai[i];
            // Menambahkan nilai saat ini ke totalNilai untuk mendapatkan jumlah seluruh nilai kuis
            totalNilai += nilaiSaatIni;

            // Memeriksa apakah nilai saat ini lebih besar daripada rekor tertinggi sementara
            if (nilaiSaatIni > nilaiTertinggi) {
                // Memperbarui nilaiTertinggi karena ditemukan nilai kuis yang lebih tinggi
                nilaiTertinggi = nilaiSaatIni;
            }

            // Memeriksa apakah nilai saat ini lebih kecil daripada rekor terendah sementara
            if (nilaiSaatIni < nilaiTerendah) {
                // Memperbarui nilaiTerendah karena ditemukan nilai kuis yang lebih rendah
                nilaiTerendah = nilaiSaatIni;
            }
        }

        // Mengonversi totalNilai ke double sebelum dibagi jumlah kuis agar hasil rata-rata tetap mempertahankan angka desimal
        double rataRata = (double) totalNilai / daftarNilai.length;
        // Menyiapkan variabel teks untuk menyimpan status kelulusan berdasarkan nilai rata-rata
        String status;

        // Memeriksa apakah rata-rata kuis Andi memenuhi syarat minimal 70 untuk dinyatakan lulus
        if (rataRata >= BATAS_LULUS) {
            // Menetapkan status Lulus karena rata-rata telah mencapai atau melampaui batas minimal
            status = "Lulus";
        // Menangani kondisi ketika rata-rata masih berada di bawah batas minimal kelulusan
        } else {
            // Menetapkan status Remedial karena Andi perlu mengulang atau memperbaiki nilainya
            status = "Remedial";
        }

        // Menampilkan nilai rata-rata kuis dengan perataan titik dua sesuai contoh keluaran
        System.out.println("Rata-rata      : " + rataRata);
        // Menampilkan nilai kuis tertinggi yang diperoleh Andi dari seluruh array
        System.out.println("Nilai tertinggi: " + nilaiTertinggi);
        // Menampilkan nilai kuis terendah yang diperoleh Andi dari seluruh array
        System.out.println("Nilai terendah : " + nilaiTerendah);
        // Menampilkan status akhir kelulusan Andi berdasarkan evaluasi percabangan
        System.out.println("Status         : " + status);
    }
}
