/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package view;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

/**
 * Antarmuka IPlayerView mendefinisikan kontrak tentang bagaimana sebuah tampilan (view)
 * pemain harus dapat berinteraksi dengan grafis.
 * Antarmuka ini memastikan bahwa setiap kelas yang mengimplementasikannya
 * akan menyediakan metode untuk merender (menggambar) pemain di layar,
 * serta metode untuk memuat sprite pemain.
 *
 * Penting: Antarmuka ini tidak lagi memiliki referensi ke `PlayerModel`.
 */
public interface IPlayerView {
    /**
     * Merender (menggambar) pemain di layar.
     * Metode ini bertanggung jawab untuk menampilkan gambar pemain pada posisi tertentu.
     *
     * @param g2 Objek Graphics2D tempat pemain akan digambar.
     * @param x Koordinat X posisi pemain di layar.
     * @param y Koordinat Y posisi pemain di layar.
     * @param sprite Objek BufferedImage yang merupakan gambar (frame sprite) pemain yang akan digambar saat ini.
     * @param tileSize Ukuran satu ubin (tile) dalam piksel, digunakan untuk penskalaan atau penempatan.
     */
    void renderPlayer(Graphics2D g2, int x, int y, BufferedImage sprite, int tileSize);

    /**
     * Memuat semua sprite (gambar animasi) pemain.
     * Metode ini sekarang mengembalikan koleksi sprite yang dimuat.
     * View bertanggung jawab untuk memuat dari file, dan Presenter yang akan menerima
     * serta menyimpan sprite ini ke Model.
     
     * @return Sebuah array 2D dari BufferedImage yang merepresentasikan semua sprite pemain.
     */
    BufferedImage[][] loadPlayerSprites();
}