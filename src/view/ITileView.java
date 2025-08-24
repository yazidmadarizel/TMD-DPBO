/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package view;

import java.awt.Graphics2D; // Diperlukan untuk objek grafis yang digunakan untuk menggambar
import java.awt.image.BufferedImage; // Diperlukan untuk gambar tile

/**
 * Antarmuka `ITileView` mendefinisikan kontrak tentang apa yang harus dapat dilakukan
 * oleh sebuah tampilan (view) ubin (tile) dalam permainan.
 * Antarmuka ini memastikan bahwa setiap kelas yang mengimplementasikannya
 * akan menyediakan metode untuk menerima data ubin dan data peta,
 * serta metode untuk menggambar ubin-ubin tersebut di layar.
 * Ini memisahkan secara jelas logika tampilan dari data dan kontrol ubin.
 */
public interface ITileView {
    /**
     * Metode ini digunakan untuk menyediakan array objek `BufferedImage` (gambar ubin) ke tampilan.
     * Array ini berisi gambar untuk setiap jenis ubin yang tersedia.
     *
     * @param tileImages Array objek `BufferedImage` yang akan digunakan oleh tampilan untuk menggambar ubin.
     */
    void setTileImages(BufferedImage[] tileImages);

    /**
     * Metode ini digunakan untuk menyediakan data tata letak peta (map data) ke tampilan.
     * Data ini berupa array 2D integer yang merepresentasikan nomor identifikasi
     * dari setiap ubin di posisi tertentu dalam peta.
     *
     * @param mapTileNum Array 2D integer yang berisi nomor ubin untuk setiap lokasi di peta.
     */
    void setMapTileNumbers(int[][] mapTileNum);

    /**
     * Metode ini bertanggung jawab untuk menggambar semua ubin peta di layar.
     * Implementasi metode ini akan menggunakan data ubin dan data peta yang telah disetel
     * sebelumnya untuk merender seluruh latar belakang permainan.
     *
     * @param g2 Objek `Graphics2D` tempat ubin-ubin akan digambar.
     * @param maxScreenCol Jumlah kolom ubin maksimal di layar.
     * @param maxScreenRow Jumlah baris ubin maksimal di layar.
     * @param tileSize Ukuran satu ubin dalam piksel, digunakan untuk perhitungan posisi dan penskalaan.
     */
    void drawTiles(Graphics2D g2, int maxScreenCol, int maxScreenRow, int tileSize);
}