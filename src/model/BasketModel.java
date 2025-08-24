/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package model;

import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.Rectangle;


public class BasketModel extends Entity { // BasketModel mewarisi dari kelas Entity
    
    private int width; // Lebar gambar keranjang
    private int height; // Tinggi gambar keranjang
    private BufferedImage basketImage; // Objek gambar untuk keranjang
    private boolean imageLoaded = false; // Status apakah gambar berhasil dimuat

    /**
     * Konstruktor untuk BasketModel.
     * Mengatur posisi dan ukuran keranjang berdasarkan dimensi layar.
     *
     * @param screenWidth Lebar layar permainan.
     * @param screenHeight Tinggi layar permainan.
     * @param tileSize Ukuran tile (ubin) yang digunakan dalam permainan, untuk penyesuaian posisi.
     */
    public BasketModel(int screenWidth, int screenHeight, int tileSize) {
        
        super(); // Memanggil konstruktor default dari kelas induk (Entity)

        this.width = 120; // Mengatur lebar keranjang
        this.height = 100; // Mengatur tinggi keranjang
        
        // Menghitung posisi X agar keranjang berada di sisi kanan layar dengan sedikit jarak (tileSize)
        this.x = screenWidth - width - tileSize;
        // Menghitung posisi Y agar keranjang berada di tengah vertikal layar
        this.y = (screenHeight / 2) - (height / 2);
        
        // Mengatur area tabrakan (solidArea) untuk keranjang.
        // Penyesuaian `y + 15` dan `height - 15` dilakukan untuk membuat area tabrakan
        // lebih akurat pada bagian 'mulut' keranjang, bukan seluruh gambar.
        this.solidArea = new Rectangle(this.x, this.y + 15, this.width, this.height - 15);
        
        loadImage(); // Memuat gambar keranjang saat objek dibuat
    }

    /**
     * Memuat gambar keranjang dari resource.
     */
    private void loadImage() {
        try {
            // Membaca gambar keranjang dari path "/objects/basket.png"
            basketImage = ImageIO.read(getClass().getResourceAsStream("/assets/objects/basket.png"));
            imageLoaded = true; // Set status gambar berhasil dimuat
            
        } catch (IOException e) {
            // Menangani error jika gambar gagal dimuat
            e.printStackTrace(); // Cetak jejak stack error
            imageLoaded = false; // Set status gambar gagal dimuat
        }
    }

    // --- Metode Getters (Pengambil Nilai) ---

    /**
     * Mengembalikan lebar keranjang.
     * @return Lebar keranjang dalam piksel.
     */
    public int getWidth() {
        return width;
    }

    /**
     * Mengembalikan tinggi keranjang.
     * @return Tinggi keranjang dalam piksel.
     */
    public int getHeight() {
        return height;
    }

    /**
     * Mengembalikan objek BufferedImage yang merepresentasikan gambar keranjang.
     * @return BufferedImage dari keranjang.
     */
    public BufferedImage getBasketImage() {
        return basketImage;
    }

    /**
     * Memeriksa apakah gambar keranjang berhasil dimuat.
     * @return true jika gambar berhasil dimuat, false jika tidak.
     */
    public boolean isImageLoaded() {
        return imageLoaded;
    }

    /**
     * Mengoverride metode getBounds() dari kelas Entity.
     * Mengembalikan area solid (area tabrakan) keranjang.
     * @return Objek Rectangle yang merepresentasikan area tabrakan keranjang.
     */
    @Override 
    public Rectangle getBounds() {
        return this.solidArea; // Mengembalikan area tabrakan yang telah disesuaikan
    }
}