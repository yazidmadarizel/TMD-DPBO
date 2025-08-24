/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package view;

import java.awt.Color;          // Diperlukan untuk warna
import java.awt.Graphics2D;     // Diperlukan untuk menggambar grafis 2D
import java.awt.image.BufferedImage; // Diperlukan untuk bekerja dengan gambar

/**
 * BasketView mengimplementasikan antarmuka IBasketView.
 * Kelas ini bertanggung jawab untuk menampilkan representasi visual keranjang
 * di layar permainan. Ia dapat menggambar keranjang menggunakan gambar (sprite)
 * atau, sebagai fallback, menggunakan bentuk dasar jika gambar gagal dimuat.
 */
public class BasketView implements IBasketView {

    /**
     * Metode utama untuk menggambar keranjang di layar.
     * Metode ini memeriksa apakah gambar keranjang telah dimuat.
     * Jika ya, gambar akan ditampilkan. Jika tidak, bentuk dasar keranjang akan digambar.
     *
     * @param g2 Objek Graphics2D yang digunakan untuk menggambar.
     * @param x Koordinat X posisi keranjang.
     * @param y Koordinat Y posisi keranjang.
     * @param width Lebar gambar/bentuk keranjang.
     * @param height Tinggi gambar/bentuk keranjang.
     * @param image Objek BufferedImage yang berisi gambar keranjang. Bisa null jika tidak ada gambar.
     * @param imageLoaded Status boolean yang menunjukkan apakah gambar berhasil dimuat.
     */
    @Override
    public void drawBasket(Graphics2D g2, int x, int y, int width, int height, BufferedImage image, boolean imageLoaded) {
        // Cek apakah gambar berhasil dimuat dan objek gambar tidak null
        if (imageLoaded && image != null) {
            // Jika gambar ada, gambar gambar tersebut pada posisi dan ukuran yang ditentukan
            g2.drawImage(image, x, y, width, height, null);
        } else {
            // Jika gambar tidak dimuat atau null, gambar bentuk default keranjang
            drawBasketShapes(g2, x, y, width, height);
        }
    }

    /**
     * Metode pembantu untuk menggambar bentuk dasar keranjang.
     * Ini digunakan sebagai fallback jika gambar keranjang tidak tersedia.
     * Bentuk ini merepresentasikan keranjang dengan beberapa persegi panjang berwarna.
     *
     * @param g2 Objek Graphics2D yang digunakan untuk menggambar.
     * @param x Koordinat X posisi keranjang.
     * @param y Koordinat Y posisi keranjang.
     * @param width Lebar bentuk keranjang.
     * @param height Tinggi bentuk keranjang.
     */
    private void drawBasketShapes(Graphics2D g2, int x, int y, int width, int height) {
        // Menggambar dasar keranjang (bagian bawah) dengan warna abu-abu gelap
        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(x, y + height - 10, width, 10); // Posisi Y disesuaikan agar di bagian bawah

        // Menggambar sisi kiri keranjang dengan warna abu-abu gelap
        g2.fillRect(x, y + 20, 8, height - 20); // Posisi Y disesuaikan dari atas, lebar 8 piksel

        // Menggambar sisi kanan keranjang dengan warna abu-abu gelap
        g2.fillRect(x + width - 8, y + 20, 8, height - 20); // Posisi X disesuaikan ke kanan, lebar 8 piksel

        // Menggambar 'bibir' atau bagian atas keranjang dengan warna abu-abu terang
        g2.setColor(Color.GRAY);
        g2.fillRect(x, y + 15, width, 8); // Sedikit di bawah bagian atas keseluruhan gambar/bentuk
    }
}