import java.util.ArrayList;
import java.util.Scanner;
/**
 * Kelas utama untuk menjalankan aplikasi Sistem Kepegawaian.
 * Aplikasi ini menyediakan fungsionalitas dasar untuk mengelola data pegawai,
 * seperti menambah, menampilkan, dan menghitung total gaji.
 *
 * @author [Nama Anda]
 * @version 1.0
 */
class SistemKepegawaian {
    private static ArrayList<Pegawai> daftarPegawai = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);
    /**
     * Method main sebagai titik masuk (entry point) utama aplikasi.
     * Method ini mengelola alur utama program dan perulangan menu.
     *
     * @param args Argumen baris perintah (tidak digunakan dalam aplikasi ini).
     */
    public static void main(String[] args) {
        int pilih;
        do {
            tampilMenu();
            pilih = input.nextInt();
            input.nextLine();
            switch (pilih) {
                case 1 -> tambahPegawai();
                case 2 -> tampilkanPegawai();
                case 3 -> hitungTotalGaji();
                case 4 -> cariPegawai();
                case 5 -> System.out.println("Keluar dari program...");
                default -> System.out.println("Pilihan tidak valid!");
            }
        } while (pilih != 4);
    }
    /**
     * Menampilkan menu utama aplikasi ke konsol.
     */
    private static void tampilMenu() {
        System.out.println("\n=== SISTEM KEPEGAWAIAN SEDERHANA ===");
        System.out.println("1. Tambah Data Pegawai");
        System.out.println("2. Tampilkan Data Pegawai");
        System.out.println("3. Hitung Total Gaji");
        System.out.println("4. Cari Pegawai");
        System.out.println("5. Keluar");
        System.out.print("Pilih menu: ");
    }
    /**
     * Menangani proses penambahan pegawai baru.
     * Meminta input dari pengguna untuk nama, jabatan, dan gaji,
     * lalu membuat objek Pegawai baru dan menambahkannya ke daftar.
     */
    private static void tambahPegawai() {
        System.out.print("Nama Pegawai: ");
        String nama = input.nextLine();
        System.out.print("Jabatan: ");
        String jabatan = input.nextLine();
        System.out.print("Gaji: ");
        double gaji = input.nextDouble();
        daftarPegawai.add(new Pegawai(nama, jabatan, gaji));
    }

    private static void tampilkanPegawai() {
        System.out.println("\n--- Data Pegawai ---");
        if (daftarPegawai.isEmpty()) {
            System.out.println("Belum ada data pegawai.");
            return;
        }
        for (int i = 0; i < daftarPegawai.size(); i++) {
            System.out.println((i + 1) + ". " + daftarPegawai.get(i));
        }
    }
    private static void cariPegawai() {
        if (daftarPegawai.isEmpty()) {
            System.out.println("Belum ada data pegawai untuk dicari.");
            return;
        }

        System.out.print("Masukkan nama pegawai yang ingin dicari: ");
        String keyword = input.nextLine().toLowerCase();
        boolean ditemukan = false;

        System.out.println("\n--- Hasil Pencarian untuk '" + keyword + "' ---");
        for (Pegawai pegawai : daftarPegawai) {
            // Kita gunakan method getNama() yang ada di kelas Pegawai
            if (pegawai.getNama().toLowerCase().contains(keyword)) {
                System.out.println(pegawai); // toString() akan otomatis dipanggil
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Pegawai dengan nama yang mengandung '" + keyword + "' tidak ditemukan.");
        }
    }

    /**
     * Menghitung dan menampilkan total gaji dari semua pegawai yang terdaftar.
     */
    private static void hitungTotalGaji() {
        double total = 0;
        for (Pegawai p : daftarPegawai) {
            total += p.getGaji();
        }
        System.out.println("Total Gaji Seluruh Pegawai: Rp" + total);
    }
}
