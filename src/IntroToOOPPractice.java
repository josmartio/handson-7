import java.util.Scanner;

public class IntroToOOPPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Introduction to OOP
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * perbedaan antara pemrograman prosedural dan object-oriented.
         */

        // ===== SEBELUM OOP: CARA PROSEDURAL =====
        System.out.println("=== SEBELUM OOP: CARA PROSEDURAL ===");

        // Latihan 1: Data mahasiswa dengan variabel terpisah (cara lama)
        // Buat variabel untuk menyimpan data 3 mahasiswa
        // Setiap mahasiswa memiliki: nama, nim, jurusan, ipk

        String namaMhs1 = "Andi";
        String nimMhs1 = "2482001";
        String jurusanMhs1 = "Informatika";
        double ipkMhs1 = 3.75;

        String namaMhs2 = "Budi";
        String nimMhs2 = "2482002";
        String jurusanMhs2 = "Sistem Informasi";
        double ipkMhs2 = 3.10;

        String namaMhs3 = "Citra";
        String nimMhs3 = "2482003";
        String jurusanMhs3 = "Manajemen Informatika";
        double ipkMhs3 = 2.60;

        // Print semua data mahasiswa menggunakan cara prosedural
        // Implementasikan printing untuk semua mahasiswa
        System.out.println("Mahasiswa 1: " + namaMhs1 + " | " + nimMhs1 + " | " + jurusanMhs1 + " | IPK: " + ipkMhs1);
        System.out.println("Mahasiswa 2: " + namaMhs2 + " | " + nimMhs2 + " | " + jurusanMhs2 + " | IPK: " + ipkMhs2);
        System.out.println("Mahasiswa 3: " + namaMhs3 + " | " + nimMhs3 + " | " + jurusanMhs3 + " | IPK: " + ipkMhs3);

        System.out.println("\n=== MASALAH DENGAN CARA PROSEDURAL ===");
        // Tuliskan dalam komentar 3 masalah yang Anda lihat dari cara di atas
        /*
         * 1. Data sulit dikelola jika jumlah mahasiswa banyak (terlalu banyak variabel).
         * 2. Tidak ada keterkaitan antar data (setiap mahasiswa tidak punya struktur tetap).
         * 3. Tidak efisien dan rawan kesalahan saat ingin mengubah atau menambah data.
         */

        // ===== DENGAN OOP: CARA OBJECT-ORIENTED =====
        System.out.println("\n=== DENGAN OOP: CARA OBJECT-ORIENTED ===");

        // Latihan 2: Menggunakan class Mahasiswa (akan dibuat di bawah)
        // Buat 3 object Mahasiswa
        // Set data untuk setiap mahasiswa
        // Print menggunakan method dari class

        // Buat object mahasiswa dan isi datanya
        Mahasiswa m1 = new Mahasiswa("Andi", "2482001", "Informatika", 3.75);
        Mahasiswa m2 = new Mahasiswa("Budi", "2482002", "Sistem Informasi", 3.10);
        Mahasiswa m3 = new Mahasiswa("Citra", "2482003", "Manajemen Informatika", 2.60);

        m1.tampilkanInfo();
        m2.tampilkanInfo();
        m3.tampilkanInfo();

        // ===== ANALOGI DUNIA NYATA =====
        System.out.println("\n=== ANALOGI DUNIA NYATA ===");

        // Latihan 3: Implementasi analogi perpustakaan
        // Buat beberapa object Buku
        // Buat object Mahasiswa yang meminjam buku
        // Simulasikan proses peminjaman

        Buku b1 = new Buku("Pemrograman Java", "Dian Saputra", "ISBN001", 2020, true);
        Buku b2 = new Buku("Struktur Data", "Sinta Dewi", "ISBN002", 2019, true);
        Buku b3 = new Buku("Basis Data", "Rafi Ahmad", "ISBN003", 2021, true);

        Perpustakaan perpus = new Perpustakaan();
        System.out.println("Sebelum dipinjam:");
        b1.tampilkanInfo();

        System.out.println("\n" + m1.nama + " meminjam buku...");
        perpus.pinjamBuku(m1, b1);

        System.out.println("Setelah dipinjam:");
        b1.tampilkanInfo();

        System.out.println("\n" + m1.nama + " mengembalikan buku...");
        perpus.kembalikanBuku(m1, b1);

        System.out.println("Setelah dikembalikan:");
        b1.tampilkanInfo();

        // ===== KEUNTUNGAN OOP =====
        System.out.println("\n=== KEUNTUNGAN OOP ===");
        /*
         * 1. Kode lebih terstruktur dan mudah dikelola.
         * 2. Reusable: class bisa digunakan kembali di program lain.
         * 3. Memudahkan pengembangan jangka panjang.
         * 4. Data dan perilaku objek disatukan.
         * 5. Lebih mudah diperluas tanpa mengubah banyak bagian kode.
         */
    }
}

// ===== DEFINISI CLASS =====

// Buat class Mahasiswa dengan struktur berikut:
class Mahasiswa {
    // Instance variables
    String nama;
    String nim;
    String jurusan;
    double ipk;

    // Constructor
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // Methods
    public void tampilkanInfo() {
        System.out.println(nama + " (" + nim + ") - " + jurusan + " | IPK: " + ipk + " | " + predikat());
    }

    public boolean isLulus() {
        return ipk >= 2.75;
    }

    public String predikat() {
        if (ipk >= 3.5)
            return "Cumlaude";
        else if (ipk >= 3.0)
            return "Baik";
        else if (ipk >= 2.75)
            return "Cukup";
        else
            return "Tidak Lulus";
    }
}

// Buat class Buku dengan struktur berikut:
class Buku {
    // Instance variables
    String judul;
    String penulis;
    String isbn;
    int tahunTerbit;
    boolean tersedia;

    // Constructor
    public Buku(String judul, String penulis, String isbn, int tahunTerbit, boolean tersedia) {
        this.judul = judul;
        this.penulis = penulis;
        this.isbn = isbn;
        this.tahunTerbit = tahunTerbit;
        this.tersedia = tersedia;
    }

    // Methods
    public void tampilkanInfo() {
        System.out.println(judul + " oleh " + penulis + " (" + tahunTerbit + ") | " +
                (tersedia ? "Tersedia" : "Dipinjam"));
    }

    public void pinjam() {
        if (tersedia) {
            tersedia = false;
            System.out.println("Buku \"" + judul + "\" berhasil dipinjam.");
        } else {
            System.out.println("Buku \"" + judul + "\" sedang dipinjam.");
        }
    }

    public void kembalikan() {
        if (!tersedia) {
            tersedia = true;
            System.out.println("Buku \"" + judul + "\" telah dikembalikan.");
        } else {
            System.out.println("Buku \"" + judul + "\" sudah tersedia.");
        }
    }
}

// Buat class Perpustakaan yang mengelola buku dan peminjaman
class Perpustakaan {
    public void pinjamBuku(Mahasiswa m, Buku b) {
        System.out.println(m.nama + " mencoba meminjam \"" + b.judul + "\"...");
        b.pinjam();
    }

    public void kembalikanBuku(Mahasiswa m, Buku b) {
        System.out.println(m.nama + " mengembalikan \"" + b.judul + "\"...");
        b.kembalikan();
    }
}
