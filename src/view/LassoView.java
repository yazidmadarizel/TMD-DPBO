// LassoView.java - Fixed version
/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package view;

import java.awt.Color;          // Diperlukan untuk mengatur warna
import java.awt.Graphics2D;     // Diperlukan untuk menggambar grafis 2D
import java.awt.geom.AffineTransform; // Diperlukan untuk transformasi grafis (rotasi, translasi)
import java.awt.image.BufferedImage; // Diperlukan untuk bekerja dengan objek gambar
import java.io.IOException;     // Diperlukan untuk menangani kesalahan I/O

import javax.imageio.ImageIO;   // Diperlukan untuk membaca file gambar

/**
 * `LassoView` adalah implementasi dari antarmuka `ILassoView`.
 * Kelas ini bertanggung jawab untuk menggambar visual lasso di layar permainan,
 * termasuk tali lasso dan kepala lasso. Ini memuat gambar kepala lasso saat inisialisasi
 * dan menyediakan fallback (bentuk dasar) jika gambar gagal dimuat.
 */
public class LassoView implements ILassoView {

    private BufferedImage lassoHeadImage; // Objek gambar untuk kepala lasso

    /**
     * Konstruktor untuk `LassoView`.
     * Saat objek dibuat, secara otomatis mencoba memuat gambar kepala lasso.
     */
    public LassoView() {
        getLassoHeadImage(); // Memuat gambar kepala lasso saat inisialisasi
    }

    /**
     * Mengatur gambar kepala lasso dari luar.
     * Metode ini mengimplementasikan metode dari `ILassoView`.
     * @param image Objek `BufferedImage` yang akan digunakan sebagai gambar kepala lasso.
     */
    @Override
    public void setLassoHeadImage(BufferedImage image) {
        this.lassoHeadImage = image;
    }

    /**
     * Metode privat untuk memuat gambar kepala lasso dari sumber daya (resources).
     * Jika terjadi kesalahan saat memuat gambar, pesan kesalahan akan dicetak ke konsol.
     */
    private void getLassoHeadImage() {
        try {
            // Membaca gambar kepala lasso dari path "/objects/lasso_head.png"
            lassoHeadImage = ImageIO.read(getClass().getResourceAsStream("/assets/objects/lasso_head.png"));
            
        } catch (IOException e) {
            // Menangkap dan mencetak kesalahan jika gagal memuat gambar karena masalah I/O
            System.err.println("Gagal memuat gambar kepala lasso: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            // Menangkap dan mencetak kesalahan tak terduga lainnya
            System.err.println("Kesalahan tak terduga saat memuat gambar kepala lasso: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Menggambar lasso di layar, terdiri dari tali dan kepala lasso.
     * Kepala lasso dapat dirotasi sesuai sudut yang diberikan.
     * Jika gambar kepala lasso tidak tersedia, bentuk oval sederhana akan digambar sebagai fallback.
     *
     * @param g2 Objek `Graphics2D` tempat lasso akan digambar.
     * @param startX Koordinat X dari titik awal (pangkal) tali lasso.
     * @param startY Koordinat Y dari titik awal (pangkal) tali lasso.
     * @param endX Koordinat X dari titik akhir (ujung) tali lasso dan pusat kepala lasso.
     * @param endY Koordinat Y dari titik akhir (ujung) tali lasso dan pusat kepala lasso.
     * @param headImage Objek `BufferedImage` yang merepresentasikan gambar kepala lasso yang opsional.
     * Jika ini null, `lassoHeadImage` internal akan digunakan.
     * @param headSize Ukuran (lebar dan tinggi) kepala lasso dalam piksel.
     * @param angle Sudut rotasi kepala lasso dalam radian.
     */
    @Override
    public void drawLasso(Graphics2D g2, int startX, int startY, int endX, int endY,
                          BufferedImage headImage, int headSize, double angle) {
        
        // Menggambar tali lasso
        g2.setColor(Color.CYAN); // Mengatur warna tali menjadi cyan
        // Menghitung sudut untuk titik attachment tali pada kepala lasso, berlawanan dengan arah lemparan
        double ropeAttachAngle = angle - Math.PI; 
        // Menghitung posisi titik attachment tali pada lingkaran kepala lasso
        int attachX = (int) (endX + (headSize / 2) * Math.cos(ropeAttachAngle));
        int attachY = (int) (endY + (headSize / 2) * Math.sin(ropeAttachAngle));
        g2.drawLine(startX, startY, attachX, attachY); // Menggambar garis dari start ke titik attachment

        // PERBAIKAN: Gunakan `lassoHeadImage` internal jika parameter `headImage` adalah null.
        // Ini memastikan bahwa lasso selalu mencoba menggunakan gambar yang dimuat secara internal
        // jika presenter tidak secara eksplisit memberikannya.
        BufferedImage imageToUse = (headImage != null) ? headImage : this.lassoHeadImage;

        // Menggambar kepala lasso
        if (imageToUse != null) {
            // Simpan transformasi grafis lama sebelum melakukan transformasi untuk kepala lasso
            AffineTransform oldTransform = g2.getTransform();
            int centerX = endX; // Pusat rotasi dan gambar kepala lasso adalah endX
            int centerY = endY; // Pusat rotasi dan gambar kepala lasso adalah endY

            // Translasi (pindahkan) sistem koordinat ke pusat kepala lasso
            g2.translate(centerX, centerY);
            // Rotasi sistem koordinat sesuai dengan sudut lasso
            g2.rotate(angle);

            // Gambar kepala lasso. Posisi (-headSize / 2, -headSize / 2) menempatkan
            // titik tengah gambar di pusat rotasi (yang sudah ditranslasikan ke centerX, centerY).
            g2.drawImage(imageToUse, -headSize / 2, -headSize / 2,
                         headSize, headSize, null);

            // Kembalikan transformasi grafis ke keadaan semula setelah menggambar kepala lasso
            g2.setTransform(oldTransform);
        } else {
            // Fallback: gambar oval sederhana jika gambar kepala lasso tidak tersedia
            g2.setColor(Color.ORANGE); // Mengatur warna oval menjadi oranye
            g2.fillOval(endX - headSize/2, endY - headSize/2, headSize, headSize); // Menggambar oval terisi
            // Cetak pesan ke konsol untuk debugging jika menggunakan fallback
            System.out.println("Menggambar fallback kepala lasso di: " + endX + ", " + endY);
        }
    }

    /**
     * Metode untuk debugging: memeriksa apakah gambar kepala lasso berhasil dimuat.
     * @return `true` jika `lassoHeadImage` tidak null (berarti gambar berhasil dimuat), `false` jika tidak.
     */
    public boolean hasImage() {
        return lassoHeadImage != null;
    }
}