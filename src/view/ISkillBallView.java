/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package view;

import java.awt.Graphics2D;     // Diperlukan untuk objek grafis yang digunakan untuk menggambar
import java.awt.image.BufferedImage; // Diperlukan untuk representasi gambar dalam memori
import java.awt.Font;          // Diperlukan untuk pengaturan font teks

/**
 * Antarmuka `ISkillBallView` mendefinisikan kontrak tentang apa yang harus dapat dilakukan
 * oleh sebuah tampilan (view) bola skill.
 * Antarmuka ini memastikan bahwa setiap kelas yang mengimplementasikannya
 * akan menyediakan metode untuk menggambar bola skill di layar,
 * termasuk gambarnya dan nilai poin yang terkait.
 * Ini memisahkan secara jelas logika tampilan dari data dan kontrol bola.
 */
public interface ISkillBallView {
    /**
     * Metode ini bertanggung jawab untuk menggambar bola skill di layar.
     * Implementasi metode ini akan menentukan bagaimana bola ditampilkan,
     * termasuk gambarnya dan teks nilai poin di atasnya.
     *
     * @param g2 Objek `Graphics2D` tempat bola skill akan digambar.
     * @param x Koordinat X posisi bola skill di layar.
     * @param y Koordinat Y posisi bola skill di layar.
     * @param size Ukuran (lebar dan tinggi) bola skill dalam piksel.
     * @param image Objek `BufferedImage` yang merepresentasikan gambar bola skill yang akan digambar.
     * @param value Nilai poin integer dari bola skill ini, yang akan ditampilkan sebagai teks.
     * @param valueFont Objek `Font` yang akan digunakan untuk menggambar teks nilai poin.
     */
    void drawSkillBall(Graphics2D g2, int x, int y, int size, BufferedImage image, int value, Font valueFont);
}