/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package model;

// Kelas MenuEntry merepresentasikan entri data untuk menu (Model).
// Ini adalah objek data sederhana (POJO - Plain Old Java Object)
// yang menyimpan informasi tentang seorang pengguna di scoreboard.
public class MenuEntry {
    private String username; // Menyimpan nama pengguna
    private int skor;        // Menyimpan skor total pengguna
    private int count;       // Menyimpan jumlah item yang dikumpulkan pengguna

    /**
     * Konstruktor untuk kelas MenuEntry.
     *
     * @param username Nama pengguna.
     * @param skor Skor total pengguna.
     * @param count Jumlah item yang dikumpulkan pengguna.
     */
    public MenuEntry(String username, int skor, int count) {
        this.username = username;
        this.skor = skor;
        this.count = count;
    }

    // --- Metode Getter ---
    // Metode ini memungkinkan kelas lain untuk membaca nilai properti privat dari objek MenuEntry.

    /**
     * Mengembalikan nama pengguna.
     *
     * @return Nama pengguna.
     */
    public String getUsername() {
        return username;
    }

    /**
     * Mengembalikan skor total pengguna.
     *
     * @return Skor total pengguna.
     */
    public int getSkor() {
        return skor;
    }

    /**
     * Mengembalikan jumlah item yang dikumpulkan pengguna.
     *
     * @return Jumlah item yang dikumpulkan.
     */
    public int getCount() {
        return count;
    }

    // --- Metode Setter ---
    // Metode ini memungkinkan kelas lain untuk mengubah nilai properti privat dari objek MenuEntry.

    /**
     * Mengatur atau memperbarui nama pengguna.
     *
     * @param username Nama pengguna baru.
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Mengatur atau memperbarui skor total pengguna.
     *
     * @param skor Skor total baru.
     */
    public void setSkor(int skor) {
        this.skor = skor;
    }

    /**
     * Mengatur atau memperbarui jumlah item yang dikumpulkan pengguna.
     *
     * @param count Jumlah item yang dikumpulkan yang baru.
     */
    public void setCount(int count) {
        this.count = count;
    }
}