/**
 * Kelas Pegawai merepresentasikan entitas seorang pegawai.
 * Kelas ini menyimpan informasi dasar seperti nama, jabatan, dan gaji.
 *
 * @author [Danishwara]
 * @version 1.0
 */
class Pegawai {
    private String nama;
    private String jabatan;
    private double gaji;
    /**
     * Konstruktor untuk membuat objek Pegawai baru.
     *
     * @param nama    Nama lengkap dari pegawai.
     * @param jabatan Posisi atau jabatan yang dipegang oleh pegawai.
     * @param gaji    Besaran gaji yang diterima pegawai.
     */
    public Pegawai(String nama, String jabatan, double gaji) {
        this.nama = nama;
        this.jabatan = jabatan;
        this.gaji = gaji;
    }
    /**
     * Mengambil nama pegawai.
     * @return String yang merepresentasikan nama pegawai.
     */
    public String getNama() { return nama; }
    /**
     * Mengambil jabatan pegawai.
     * @return String yang merepresentasikan jabatan pegawai.
     */
    public String getJabatan() { return jabatan; }
    /**
     * Mengambil gaji pegawai.
     * @return double yang merepresentasikan gaji pegawai.
     */
    public double getGaji() { return gaji; }
    /**
     * Mengembalikan representasi String dari objek Pegawai.
     * Formatnya adalah "Nama - Jabatan - RpGaji".
     *
     * @return String informasi lengkap pegawai.
     */
    @Override
    public String toString() {
        return nama + " - " + jabatan + " - Rp" + gaji;
    }
}