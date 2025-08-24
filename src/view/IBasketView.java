/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package view;

import java.awt.Graphics2D;     // Diperlukan untuk objek grafis yang digunakan untuk menggambar
import java.awt.image.BufferedImage; // Diperlukan untuk representasi gambar dalam memori

/**
 * Antarmuka IBasketView mendefinisikan kontrak untuk bagaimana sebuah tampilan (view)
 * keranjang harus dapat digambar.
 * Antarmuka ini memastikan bahwa setiap kelas yang mengimplementasikannya
 * akan menyediakan metode untuk menggambar keranjang di layar,
 * memisahkan logika tampilan dari data dan kontrol.
 */
public interface IBasketView {
    /**
     * Metode ini bertanggung jawab untuk menggambar keranjang di layar.
     * Implementasi metode ini akan menentukan bagaimana keranjang ditampilkan
     * (misalnya, sebagai gambar atau bentuk geometris).
     *
     * @param g2 Objek Graphics2D tempat keranjang akan digambar.
     * @param x Koordinat X dari posisi keranjang.
     * @param y Koordinat Y dari posisi keranjang.
     * @param width Lebar keranjang yang akan digambar.
     * @param height Tinggi keranjang yang akan digambar.
     * @param image Objek BufferedImage yang merepresentasikan gambar keranjang. Bisa null jika keranjang digambar tanpa gambar.
     * @param imageLoaded Status boolean yang menunjukkan apakah gambar keranjang berhasil dimuat.
     */
    void drawBasket(Graphics2D g2, int x, int y, int width, int height, BufferedImage image, boolean imageLoaded);
}