/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package presenter;

import model.BasketModel; // Mengimpor model data keranjang
import view.BasketView;   // Mengimpor view untuk keranjang

import java.awt.Graphics2D;      // Diperlukan untuk menggambar grafis
import java.awt.Rectangle;       // Diperlukan untuk objek area tabrakan
import java.awt.image.BufferedImage; // Diperlukan untuk gambar

/**
 * Presenter untuk Keranjang (Basket).
 * Kelas ini bertindak sebagai perantara antara BasketModel (data) dan IBasketView (tampilan).
 * Ia mengambil data dari model dan menginstruksikan view untuk menampilkan data tersebut,
 * sesuai dengan pola desain Model-View-Presenter (MVP).
 */
public class BasketPresenter {
    private BasketModel model;    // Referensi ke model data keranjang
    private BasketView view;     // Referensi ke antarmuka view keranjang

    /**
     * Konstruktor untuk BasketPresenter.
     * Menginisialisasi presenter dengan model dan view yang sesuai.
     *
     * @param model Objek BasketModel yang berisi data keranjang.
     * @param view Objek IBasketView yang bertanggung jawab menampilkan keranjang.
     */
    public BasketPresenter(BasketModel model, BasketView view) {
        this.model = model; // Mengatur model
        this.view = view;   // Mengatur view
    }

    /**
     * Metode untuk menggambar keranjang.
     * Presenter mendapatkan semua data yang diperlukan dari model,
     * kemudian meneruskannya ke view untuk proses penggambaran.
     *
     * @param g2 Objek Graphics2D yang digunakan untuk menggambar.
     */
    public void draw(Graphics2D g2) {
        // Presenter mendapatkan data yang relevan dari model
        int x = model.getX();             // Posisi X keranjang
        int y = model.getY();             // Posisi Y keranjang
        int width = model.getWidth();     // Lebar gambar keranjang
        int height = model.getHeight();   // Tinggi gambar keranjang
        BufferedImage image = model.getBasketImage(); // Gambar keranjang
        boolean imageLoaded = model.isImageLoaded();  // Status apakah gambar sudah dimuat

        // Dan menginstruksikan view untuk menggambar keranjang dengan data tersebut
        view.drawBasket(g2, x, y, width, height, image, imageLoaded);
    }

    /**
     * Mengembalikan batas area tabrakan (collision bounds) dari keranjang.
     * Ini digunakan untuk deteksi kolisi dengan objek lain.
     *
     * @return Objek Rectangle yang merepresentasikan batas keranjang.
     */
    public Rectangle getBasketBounds() {
        return model.getBounds(); // Mengambil batas dari model
    }
}