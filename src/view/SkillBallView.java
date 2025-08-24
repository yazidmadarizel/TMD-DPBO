/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package view;

import java.awt.Color;          // Diperlukan untuk mengatur warna
import java.awt.Font;           // Diperlukan untuk mengatur font teks
import java.awt.Graphics2D;     // Diperlukan untuk menggambar grafis 2D
import java.awt.image.BufferedImage; // Diperlukan untuk bekerja dengan objek gambar

/**
 * `SkillBallView` adalah implementasi dari antarmuka `ISkillBallView`.
 * Kelas ini bertanggung jawab untuk menggambar visual bola skill di layar permainan.
 * Bola akan digambar menggunakan gambar (sprite) yang diberikan,
 * dan nilainya akan ditampilkan sebagai teks di tengah bola.
 * Jika gambar gagal dimuat, bentuk lingkaran default akan digunakan sebagai fallback.
 */
public class SkillBallView implements ISkillBallView {

    /**
     * Menggambar bola skill di layar, termasuk gambarnya dan nilai poinnya.
     *
     * @param g2 Objek `Graphics2D` tempat bola skill akan digambar.
     * @param x Koordinat X posisi bola skill di layar.
     * @param y Koordinat Y posisi bola skill di layar.
     * @param size Ukuran (lebar dan tinggi) bola skill dalam piksel.
     * @param image Objek `BufferedImage` yang merepresentasikan gambar bola skill yang akan digambar.
     * @param value Nilai poin integer dari bola skill ini, yang akan ditampilkan sebagai teks.
     * @param valueFont Objek `Font` yang akan digunakan untuk menggambar teks nilai poin.
     */
    @Override
    public void drawSkillBall(Graphics2D g2, int x, int y, int size, BufferedImage image, int value, Font valueFont) {
        // Cek apakah gambar bola tersedia
        if (image != null) {
            // Jika gambar ada, gambar gambar tersebut pada posisi dan ukuran yang ditentukan
            g2.drawImage(image, x, y, size, size, null);
        } else {
            // Fallback: gambar lingkaran default jika gambar gagal dimuat
            g2.setColor(Color.BLUE); // Mengatur warna lingkaran menjadi biru
            g2.fillOval(x, y, size, size); // Menggambar lingkaran terisi
        }

        // Menggambar nilai bola di tengah-tengah bola
        g2.setColor(Color.BLACK); // Mengatur warna teks menjadi hitam
        g2.setFont(valueFont);   // Mengatur font untuk teks nilai
        String valueString = String.valueOf(value); // Konversi nilai integer menjadi string

        // Hitung posisi teks agar berada di tengah bola
        int textWidth = g2.getFontMetrics().stringWidth(valueString);      // Lebar teks
        int textAscent = g2.getFontMetrics().getAscent();                // Jarak dari baseline ke atas teks
        int textDescent = g2.getFontMetrics().getDescent();              // Jarak dari baseline ke bawah teks
        int textX = x + (size - textWidth) / 2;                           // Posisi X untuk memusatkan teks
        // Posisi Y untuk memusatkan teks secara vertikal, disesuaikan dengan ascent
        int textY = y + (size - (textAscent + textDescent)) / 2 + textAscent; 

        g2.drawString(valueString, textX, textY); // Gambar teks nilai
    }
}