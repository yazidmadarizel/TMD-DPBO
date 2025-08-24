/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package model;

import java.awt.image.BufferedImage;
import java.awt.Rectangle;
import java.util.Random;
import java.io.IOException;
import javax.imageio.ImageIO;


public class SkillBallModel extends Entity { // SkillBallModel mewarisi dari kelas Entity
    
    // --- Properti Status dan Gerakan Bola ---
    private boolean active;         // Status apakah bola aktif (sedang muncul di layar)
    private boolean movingToBasket; // Status apakah bola sedang bergerak menuju keranjang
    private boolean inBasket;       // Status apakah bola sudah masuk ke dalam keranjang
    private int basketMoveSpeed;    // Kecepatan bola saat bergerak menuju keranjang
    
    // --- Properti Gambar dan Nilai Bola ---
    private BufferedImage[] ballImages = new BufferedImage[6]; // Array untuk menyimpan berbagai gambar bola
    private BufferedImage currentImage; // Gambar bola yang sedang ditampilkan saat ini
    private int value;              // Nilai skor yang diberikan bola ini
    private int size;               // Ukuran (lebar/tinggi) bola
    private Random random;          // Objek Random untuk menghasilkan nilai acak

    // --- Properti Dimensi Layar ---
    private int screenWidth;        // Lebar layar permainan
    private int tileSize;           // Ukuran satu ubin (tile) dalam permainan

    // --- Konstanta ---
    public static final int FIXED_X_SPACING = 100; // Spasi X tetap (saat ini tidak digunakan secara langsung di sini)

    /**
     * Konstruktor untuk SkillBallModel.
     * Menginisialisasi bola dengan posisi dan atribut default.
     *
     * @param screenWidth Lebar layar permainan.
     * @param screenHeight Tinggi layar permainan (tidak langsung digunakan di konstruktor ini, tapi bisa untuk random Y).
     * @param tileSize Ukuran ubin, digunakan untuk penempatan Y awal.
     */
    public SkillBallModel(int screenWidth, int screenHeight, int tileSize) {
        // Memanggil konstruktor default dari kelas induk (Entity)
        super(); 

        this.screenWidth = screenWidth;
        this.tileSize = tileSize;
        this.random = new Random(); // Inisialisasi objek Random
        loadBallImages(); // Memuat semua gambar bola

        // Mengatur status awal bola
        this.active = true; // Bola aktif secara default saat dibuat
        this.speed = 2; // Kecepatan gerakan horizontal bola
        this.movingToBasket = false; // Bola belum bergerak ke keranjang
        this.inBasket = false;       // Bola belum di dalam keranjang
        this.basketMoveSpeed = 6;    // Kecepatan saat bergerak ke keranjang
        this.size = 48; // Ukuran bola (48x48 piksel)

        // Mengatur area tabrakan (solidArea) untuk bola
        // Dimulai dari (0,0) relatif terhadap posisi bola, dengan ukuran bola
        this.solidArea = new Rectangle(0, 0, this.size, this.size); 
        
        // Menginisialisasi posisi dan nilai bola secara acak
        initializeBall();
    }

    /**
     * Memuat semua gambar bola dari resource aplikasi.
     */
    private void loadBallImages() {
        try {
            // Memuat gambar skillball_1.png hingga skillball_6.png ke dalam array
            ballImages[0] = ImageIO.read(getClass().getResourceAsStream("/assets/objects/skillball_1.png"));
            ballImages[1] = ImageIO.read(getClass().getResourceAsStream("/assets/objects/skillball_2.png"));
            ballImages[2] = ImageIO.read(getClass().getResourceAsStream("/assets/objects/skillball_3.png"));
            ballImages[3] = ImageIO.read(getClass().getResourceAsStream("/assets/objects/skillball_4.png"));
            ballImages[4] = ImageIO.read(getClass().getResourceAsStream("/assets/objects/skillball_5.png"));
            ballImages[5] = ImageIO.read(getClass().getResourceAsStream("/assets/objects/skillball_6.png"));
        } catch (IOException e) {
            // Menangani error jika gambar gagal dimuat
            e.printStackTrace();
        }
    }

    /**
     * Menginisialisasi ulang posisi, nilai, dan arah bola.
     * Dipanggil saat bola pertama kali dibuat atau saat perlu di-reset.
     */
    public void initializeBall() {
        // Memilih gambar bola secara acak dari array
        int index = random.nextInt(ballImages.length);
        this.currentImage = ballImages[index];
        // Menentukan nilai bola secara acak antara 10 dan 99
        this.value = random.nextInt(90) + 10;

        // Menentukan arah gerakan bola secara acak (kiri atau kanan)
        this.direction = random.nextBoolean() ? "left" : "right"; 
        
        // Menentukan posisi X awal bola berdasarkan arahnya
        // Jika arah "left", bola dimulai dari sisi kanan layar
        // Jika arah "right", bola dimulai dari luar sisi kiri layar
        this.x = (direction.equals("left")) ? screenWidth : -this.size; 
        // Menentukan posisi Y awal bola secara acak berdasarkan kelipatan tileSize
        this.y = (1 + random.nextInt(10)) * tileSize; // Antara 1*tileSize hingga 10*tileSize

        // Mengatur ulang status bola
        this.active = true;
        this.movingToBasket = false;
        this.inBasket = false;
        
        // Memperbarui lokasi area solid (collision box) sesuai dengan posisi bola yang baru
        this.solidArea.setLocation(x, y);
    }

    /**
     * Memperbarui status dan posisi bola setiap frame.
     * Menangani gerakan normal bola dan gerakan bola menuju keranjang.
     *
     * @param basketBounds Batas area keranjang untuk perhitungan gerakan.
     */
    public void update(Rectangle basketBounds) { 
        // Jika bola tidak aktif atau sudah di dalam keranjang, tidak perlu diupdate
        if (!active || inBasket) return;

        // Jika bola sedang bergerak menuju keranjang
        if (movingToBasket) {
            // Menghitung pusat X dari keranjang dan target Y (bagian atas keranjang)
            int basketCenterX = basketBounds.x + basketBounds.width / 2;
            int targetYForBasket = basketBounds.y;

            // Menghitung perbedaan jarak (delta X dan delta Y) antara bola dan target
            int dx = basketCenterX - (x + size / 2);
            int dy = targetYForBasket - (y + size / 2);

            // Menghitung jarak Euclidean antara bola dan target
            double distance = Math.sqrt(dx * dx + dy * dy);

            // Jika jarak sangat dekat (kurang dari kecepatan gerakan ke keranjang),
            // tempatkan bola tepat di target dan set status 'inBasket'
            if (distance < basketMoveSpeed) {
                this.x = basketCenterX - size / 2; // Pusatkan bola di keranjang
                this.y = targetYForBasket;
                inBasket = true; // Bola sudah masuk keranjang
            } else {
                // Jika masih jauh, gerakkan bola sejumlah 'basketMoveSpeed' ke arah target
                double ratio = basketMoveSpeed / distance;
                this.x += (int)(dx * ratio);
                this.y += (int)(dy * ratio);
            }
            
            // Perbarui lokasi area solid (collision box) bola
            this.solidArea.x = x;
            this.solidArea.y = y;
            return; // Keluar dari method update karena bola sedang bergerak ke keranjang
        }

        // Jika bola tidak bergerak ke keranjang, ia bergerak secara horizontal
        switch(direction) {
            case "right":
                this.x += speed; // Gerak ke kanan
                // Jika bola melewati batas kanan layar, nonaktifkan
                if (this.x > screenWidth + size) {
                    this.active = false;
                }
                break;
            case "left":
                this.x -= speed; // Gerak ke kiri
                // Jika bola melewati batas kiri layar, nonaktifkan
                // Catatan: "-size - size" berarti dua kali ukuran bola di luar batas kiri
                if (this.x < -size - size) { 
                    this.active = false;
                }
                break;
        }
        
        // Perbarui lokasi area solid (collision box) bola sesuai dengan posisi terbarunya
        this.solidArea.x = x;
        this.solidArea.y = y;
    }

    /**
     * Mengatur status bola untuk mulai bergerak menuju keranjang.
     */
    public void moveToBasket() {
        this.movingToBasket = true;
    }

    // --- Metode Getters (Pengambil Nilai) ---
    public int getSize() { return size; }
    public BufferedImage getCurrentImage() { return currentImage; }
    public int getValue() { return value; }
    public boolean isActive() { return active; }
    public boolean isInBasket() { return inBasket; }
    public boolean isMovingToBasket() { return movingToBasket; }

    // --- Metode Setters (Pengatur Nilai) ---
    public void setActive(boolean active) { this.active = active; }
    public void setInBasket(boolean inBasket) { this.inBasket = inBasket; }
    public void setMovingToBasket(boolean movingToBasket) { this.movingToBasket = movingToBasket; }
    public void setValue(int value) { this.value = value; }
}