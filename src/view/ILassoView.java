/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package view;

import java.awt.Graphics2D;     // Diperlukan untuk objek grafis yang digunakan untuk menggambar
import java.awt.image.BufferedImage; // Diperlukan untuk representasi gambar dalam memori

/**
 * Antarmuka ILassoView mendefinisikan kontrak tentang apa yang harus dapat dilakukan
 * oleh sebuah tampilan (view) lasso.
 * Antarmuka ini memastikan bahwa setiap kelas yang mengimplementasikannya
 * akan menyediakan metode untuk menggambar lasso di layar,
 * serta metode untuk mengatur gambar kepala lasso,
 * memisahkan logika tampilan dari data dan kontrol.
 */
public interface ILassoView {
    /**
     * Metode ini bertanggung jawab untuk menggambar lasso di layar.
     * Implementasi metode ini akan menentukan bagaimana lasso ditampilkan,
     * termasuk garis lasso dan gambar kepala lasso.
     *
     * @param g2 Objek Graphics2D tempat lasso akan digambar.
     * @param startX Koordinat X dari titik awal (pangkal) lasso.
     * @param startY Koordinat Y dari titik awal (pangkal) lasso.
     * @param endX Koordinat X dari titik akhir (ujung) lasso.
     * @param endY Koordinat Y dari titik akhir (ujung) lasso.
     * @param lassoHeadImage Objek BufferedImage yang merepresentasikan gambar kepala lasso. Bisa null jika tidak ada gambar.
     * @param lassoHeadSize Ukuran kepala lasso dalam piksel (lebar dan tinggi).
     * @param lassoAngle Sudut rotasi lasso dalam radian (biasanya untuk rotasi kepala lasso).
     */
    void drawLasso(Graphics2D g2, int startX, int startY, int endX, int endY,
                   BufferedImage lassoHeadImage, int lassoHeadSize, double lassoAngle);
    
    /**
     * Metode untuk presenter menyediakan gambar kepala lasso ke view.
     * Ini memungkinkan view untuk memuat dan menggunakan gambar yang disediakan
     * oleh presenter (atau model melalui presenter).
     *
     * @param image Objek BufferedImage yang akan digunakan sebagai gambar kepala lasso.
     */
    void setLassoHeadImage(BufferedImage image);
}