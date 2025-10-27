# Sistem Manajemen Kepegawaian Sederhana

Ini adalah aplikasi konsol (Command-Line Interface) sederhana yang dibangun dengan Java untuk mengelola data kepegawaian. Aplikasi ini memungkinkan pengguna untuk melakukan operasi dasar seperti menambah, melihat, dan menghitung total gaji semua pegawai.

Proyek ini merupakan implementasi untuk tugas Modul 3 Pemrograman Lanjut, yang berfokus pada dokumentasi dan penggunaan sistem kontrol versi (Git).

## Fitur Utama

* **Tambah Data Pegawai**: Menambahkan data pegawai baru ke dalam sistem, meliputi nama, jabatan, dan gaji.
* **Tampilkan Data Pegawai**: Menampilkan daftar semua pegawai yang telah terdaftar dalam format yang rapi.
* **Hitung Total Gaji**: Menghitung dan menampilkan total akumulasi gaji dari seluruh pegawai yang terdaftar.
* **Keluar**: Menghentikan eksekusi program dengan aman.

## Struktur Proyek

Proyek ini terdiri dari dua file utama:

1.  `SistemKepegawaian.java`: Berisi logika utama aplikasi, termasuk tampilan menu interaktif, pemrosesan input pengguna, dan orkestrasi alur program.
2.  `Pegawai.java`: Merupakan kelas model (POJO) yang merepresentasikan data seorang pegawai. Kelas ini bertanggung jawab untuk menyimpan atribut-atribut pegawai dan menyediakan representasi `String` dari data tersebut.

## Teknologi yang Digunakan

* **Bahasa Pemrograman**: Java
* **Library Standar**:
    * `java.util.Scanner` untuk menangani input dari pengguna.
    * `java.util.ArrayList` untuk menyimpan daftar data pegawai di memori.

## Cara Menjalankan Program

Untuk mengompilasi dan menjalankan program ini, ikuti langkah-langkah berikut:

1.  Pastikan Anda memiliki Java Development Kit (JDK) yang terinstal di komputer Anda.
2.  Letakkan kedua file (`SistemKepegawaian.java` dan `Pegawai.java`) dalam satu direktori yang sama.
3.  Buka terminal atau command prompt, lalu navigasikan ke direktori tempat Anda menyimpan file-file tersebut.
4.  Kompilasi semua file Java dengan perintah:
    ```bash
    javac *.java
    ```
5.  Setelah kompilasi berhasil, jalankan program dengan perintah:
    ```bash
    java SistemKepegawaian
    ```
6.  Aplikasi akan berjalan, dan Anda dapat berinteraksi melalui menu yang ditampilkan di konsol.