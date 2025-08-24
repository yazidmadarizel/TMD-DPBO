/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package presenter;

import model.SkillBallModel;     // Mengimpor model data untuk bola skill
import view.SkillBallView;       // Mengimpor antarmuka tampilan untuk bola skill

import java.awt.Graphics2D;      // Diperlukan untuk menggambar grafis
import java.awt.Rectangle;       // Diperlukan untuk objek area tabrakan
import java.awt.Font;            // Diperlukan untuk mengatur font teks

/**
 * SkillBallPresenter bertindak sebagai perantara antara SkillBallModel (data)
 * dan ISkillBallView (tampilan). Ia mengelola logika pembaruan posisi bola,
 * status, dan menginstruksikan view untuk menggambar bola beserta nilainya.
 */
public class SkillBallPresenter {
    private SkillBallModel model;    // Referensi ke model data bola skill
    private SkillBallView view;     // Referensi ke antarmuka tampilan bola skill
    private Font valueFont;          // Font yang digunakan untuk menampilkan nilai bola

    /**
     * Konstruktor untuk SkillBallPresenter.
     * Menginisialisasi presenter dengan model dan view yang sesuai,
     * serta mengatur font untuk tampilan nilai bola.
     *
     * @param model Objek SkillBallModel yang berisi data bola skill.
     * @param view Objek ISkillBallView yang bertanggung jawab menampilkan bola skill.
     */
    public SkillBallPresenter(SkillBallModel model, SkillBallView view) {
        this.model = model;    // Mengatur model
        this.view = view;      // Mengatur view
        // Menginisialisasi font untuk menampilkan nilai bola (Arial, Tebal, ukuran 18)
        this.valueFont = new Font("Arial", Font.BOLD, 18);
    }

    /**
     * Memperbarui status dan posisi bola skill.
     * Metode ini mendelegasikan pembaruan logika ke model.
     *
     * @param basketBounds Batas area keranjang, diperlukan oleh model untuk logika gerakan ke keranjang.
     */
    public void update(Rectangle basketBounds) {
        model.update(basketBounds); // Memanggil metode update pada model bola
    }

    /**
     * Menginstruksikan view untuk menggambar bola skill.
     * Presenter mengambil data yang diperlukan dari model dan meneruskannya ke view.
     *
     * @param g2 Objek Graphics2D yang digunakan untuk menggambar.
     */
    public void draw(Graphics2D g2) {
        // Mengambil data yang relevan dari model untuk penggambaran
        int x = model.getX();           // Posisi X bola
        int y = model.getY();           // Posisi Y bola
        int size = model.getSize();     // Ukuran bola
        int value = model.getValue();   // Nilai bola
        
        // Memanggil metode drawSkillBall pada view dengan semua data yang diperlukan
        view.drawSkillBall(g2, x, y, size, model.getCurrentImage(), value, valueFont);
    }

    /**
     * Memeriksa apakah bola skill sedang aktif (muncul di layar).
     * @return true jika bola aktif, false jika tidak.
     */
    public boolean isActive() {
        return model.isActive();
    }

    /**
     * Memeriksa apakah bola skill sudah masuk ke dalam keranjang.
     * @return true jika bola sudah di keranjang, false jika tidak.
     */
    public boolean isInBasket() {
        return model.isInBasket();
    }
    
    /**
     * Mengambil nilai skor dari bola skill ini.
     * @return Nilai integer skor bola.
     */
    public int getValue() {
        return model.getValue();
    }

    /**
     * Mengambil area batas (collision bounds) dari bola skill.
     * Digunakan untuk deteksi tabrakan.
     * @return Objek Rectangle yang merepresentasikan batas bola.
     */
    public Rectangle getBounds() {
        return model.getSolidArea(); // Mengembalikan solidArea dari model
    }

    /**
     * Menginstruksikan model bola untuk mulai bergerak menuju keranjang.
     */
    public void moveToBasket() {
        model.moveToBasket();
    }

    /**
     * Mengambil arah gerakan bola.
     * @return String yang merepresentasikan arah ("left" atau "right").
     */
    public String getDirection() {
        return model.getDirection();
    }

    /**
     * Mengambil posisi X bola.
     * @return Koordinat X bola.
     */
    public int getX() {
        return model.getX();
    }

    /**
     * Mengambil posisi Y bola.
     * @return Koordinat Y bola.
     */
    public int getY() {
        return model.getY();
    }

    /**
     * Mengambil ukuran bola.
     * @return Ukuran bola dalam piksel.
     */
    public int getSize() {
        return model.getSize();
    }

    // --- Metode Setters (Pengatur Nilai) ---
    // Metode-metode ini mendelegasikan pengaturan nilai ke model yang mendasarinya.
    
    /**
     * Mengatur posisi X bola.
     * @param x Koordinat X baru untuk bola.
     */
    public void setX(int x) {
        model.setX(x);
    }

    /**
     * Mengatur posisi Y bola.
     * @param y Koordinat Y baru untuk bola.
     */
    public void setY(int y) {
        model.setY(y);
    }

    /**
     * Mengatur arah gerakan bola.
     * @param direction Arah baru untuk bola ("left" atau "right").
     */
    public void setDirection(String direction) {
        model.setDirection(direction);
    }

    /**
     * Memeriksa apakah bola sedang dalam proses bergerak menuju keranjang.
     * @return true jika bola sedang bergerak ke keranjang, false jika tidak.
     */
    public boolean isMovingToBasket() {
        return model.isMovingToBasket();
    }
}