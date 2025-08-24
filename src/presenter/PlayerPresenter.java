/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package presenter;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.Rectangle;

import model.PlayerModel;
import view.PlayerView;

/**
 * Kelas PlayerPresenter bertanggung jawab untuk mengelola logika presentasi pemain,
 * menghubungkan antara PlayerModel (data pemain) dan PlayerView (tampilan pemain).
 * Ini menangani input pemain, pembaruan posisi, deteksi tabrakan, dan animasi sprite.
 */
public class PlayerPresenter {
    private PlayerModel model; // Model yang menyimpan data dan status pemain
    private PlayerView view;   // View yang bertanggung jawab untuk menampilkan pemain

    private int tileSize;       // Ukuran satu ubin (tile) dalam piksel
    private int screenWidth;    // Lebar layar permainan
    private int screenHeight;   // Tinggi layar permainan

    private InputManager keyH;              // Manajer input keyboard
    private CollisionManager collisionManager; // Manajer deteksi tabrakan

    /**
     * Konstruktor untuk PlayerPresenter.
     * Menginisialisasi model, view, dan dependensi lainnya.
     *
     * @param tileSize Ukuran ubin dalam piksel.
     * @param screenWidth Lebar layar permainan dalam piksel.
     * @param screenHeight Tinggi layar permainan dalam piksel.
     * @param keyH Objek InputManager untuk menangani input.
     * @param collisionManager Objek CollisionManager untuk deteksi tabrakan.
     */
    public PlayerPresenter(int tileSize, int screenWidth, int screenHeight, InputManager keyH, CollisionManager collisionManager) {
        this.tileSize = tileSize;
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.keyH = keyH;
        this.collisionManager = collisionManager;
        this.model = new PlayerModel(); // Inisialisasi model pemain
        this.view = new PlayerView();   // Inisialisasi view pemain

        initializePlayer(); // Panggil metode untuk menginisialisasi pemain
    }

    /**
     * Mengatur posisi awal pemain dan memuat sprite pemain.
     */
    private void initializePlayer() {
        // Set posisi awal pemain di tengah layar
        model.setX((screenWidth / 2) - (tileSize / 2));
        model.setY((screenHeight / 2) - (tileSize / 2));

        // --- Perubahan ada di sini ---
        // 1. Panggil loadPlayerSprites() tanpa argumen.
        // Memuat semua sprite pemain dari PlayerView dan menyimpannya dalam array 2D.
        BufferedImage[][] loadedSprites = view.loadPlayerSprites();

        // 3. Gunakan loadedSprites untuk mengisi model.
        // Memeriksa apakah sprite berhasil dimuat sebelum menggunakannya.
        if (loadedSprites != null) {
            // Mengisi sprite diam dan sprite lari untuk setiap arah ke dalam model.
            // Baris 0: Sprite arah kanan (Right)
            model.setRightStop(loadedSprites[0][0]);
            model.getRightRunSprites()[1] = loadedSprites[0][1];
            model.getRightRunSprites()[2] = loadedSprites[0][2];
            model.getRightRunSprites()[3] = loadedSprites[0][3];

            // Baris 1: Sprite arah atas (Up)
            model.setUpStop(loadedSprites[1][0]);
            model.getUpRunSprites()[1] = loadedSprites[1][1];
            model.getUpRunSprites()[2] = loadedSprites[1][2];
            model.getUpRunSprites()[3] = loadedSprites[1][3];

            // Baris 2: Sprite arah bawah (Down)
            model.setDownStop(loadedSprites[2][0]);
            model.getDownRunSprites()[1] = loadedSprites[2][1];
            model.getDownRunSprites()[2] = loadedSprites[2][2];
            model.getDownRunSprites()[3] = loadedSprites[2][3];

            // Baris 3: Sprite arah kiri (Left)
            model.setLeftStop(loadedSprites[3][0]);
            model.getLeftRunSprites()[1] = loadedSprites[3][1];
            model.getLeftRunSprites()[2] = loadedSprites[3][2];
            model.getLeftRunSprites()[3] = loadedSprites[3][3];
        } else {
            System.err.println("Gagal memuat sprite pemain. Periksa path file.");
            // Pertimbangkan untuk menangani kasus ini lebih baik, misalnya melempar exception
            // atau menggunakan sprite placeholder untuk mencegah NullPointerException.
        }
    }

    /**
     * Memperbarui status pemain setiap frame - menangani input, gerakan, tabrakan, dan animasi.
     *
     * @param isLassoActive Status apakah lasso sedang aktif (diteruskan dari GamePresenter).
     * Jika lasso aktif, pemain tidak bisa bergerak.
     */
    public void update(boolean isLassoActive) {
        // Jika lasso aktif, pemain tidak bisa bergerak, jadi langsung kembali.
        if (isLassoActive) {
            return;
        }

        // Memeriksa apakah ada tombol arah yang ditekan.
        if (keyH.upPressed || keyH.downPressed || keyH.leftPressed || keyH.rightPressed) {
            handleMovementInput();          // Menangani input gerakan.
            handleCollisionAndMovement();   // Menangani tabrakan dan pergerakan.
            updateAnimationSprite();        // Memperbarui frame animasi sprite.
        } else {
            model.setIdleSprite(); // Jika tidak ada input, set sprite ke posisi diam.
        }
    }

    /**
     * Menentukan arah gerakan pemain berdasarkan input keyboard.
     */
    private void handleMovementInput() {
        if (keyH.upPressed) {
            model.setDirection("up");
        } else if (keyH.downPressed) {
            model.setDirection("down");
        } else if (keyH.leftPressed) {
            model.setDirection("left");
        } else if (keyH.rightPressed) {
            model.setDirection("right");
        }
    }

    /**
     * Memeriksa tabrakan dengan ubin dan memperbarui posisi pemain jika tidak ada tabrakan.
     */
    private void handleCollisionAndMovement() {
        model.setCollisionOn(false);       // Reset status tabrakan
        collisionManager.checkTile(this);  // Memeriksa tabrakan dengan ubin

        // Jika tidak ada tabrakan, gerakan pemain sesuai arah.
        if (!model.isCollisionOn()) {
            switch (model.getDirection()) {
                case "up": model.moveUp(); break;
                case "down": model.moveDown(); break;
                case "left": model.moveLeft(); break;
                case "right": model.moveRight(); break;
            }
        }
    }

    /**
     * Memperbarui frame animasi sprite pemain untuk menciptakan efek gerakan.
     */
    private void updateAnimationSprite() {
        model.incrementSpriteCounter(); // Menambah counter sprite
        // Mengubah frame sprite setiap 10 tick permainan untuk kecepatan animasi.
        if (model.getSpriteCounter() > 10) {
            model.nextSpriteFrame(model.getDirection()); // Pindah ke frame sprite berikutnya
            model.resetSpriteCounter();                   // Reset counter sprite
        }
    }

    /**
     * Menggambar pemain di layar dengan sprite yang sesuai.
     *
     * @param g2 Objek Graphics2D untuk menggambar.
     */
    public void draw(Graphics2D g2) {
        BufferedImage currentSprite = getCurrentSprite(); // Mendapatkan sprite saat ini
        // Memanggil view untuk merender pemain di posisi dan dengan sprite yang ditentukan.
        view.renderPlayer(g2, model.getX(), model.getY(), currentSprite, tileSize);
    }

    /**
     * Mendapatkan sprite BufferedImage yang sesuai dengan arah dan frame animasi pemain saat ini.
     *
     * @return BufferedImage sprite pemain yang akan digambar.
     */
    private BufferedImage getCurrentSprite() {
        String direction = model.getDirection(); // Arah gerakan pemain
        int spriteNum = model.getSpriteNum();   // Nomor frame sprite

        // Memilih sprite berdasarkan arah dan nomor frame sprite.
        switch (direction) {
            case "up":
                if (spriteNum == 0) {
                    return model.getUpStop(); // Sprite diam atas
                } else if (spriteNum >= 1 && spriteNum <= model.getMaxUpRunSprites()) {
                    return model.getUpRunSprites()[spriteNum]; // Sprite lari atas
                }
                break;
            case "down":
                if (spriteNum == 0) {
                    return model.getDownStop(); // Sprite diam bawah
                } else if (spriteNum >= 1 && spriteNum <= model.getMaxDownRunSprites()) {
                    return model.getDownRunSprites()[spriteNum]; // Sprite lari bawah
                }
                break;
            case "right":
                if (spriteNum == 0) {
                    return model.getRightStop(); // Sprite diam kanan
                } else if (spriteNum >= 1 && spriteNum <= model.getMaxRightRunSprites()) {
                    return model.getRightRunSprites()[spriteNum]; // Sprite lari kanan
                }
                break;
            case "left":
                if (spriteNum == 0) {
                    return model.getLeftStop(); // Sprite diam kiri
                } else if (spriteNum >= 1 && spriteNum <= model.getMaxLeftRunSprites()) {
                    return model.getLeftRunSprites()[spriteNum]; // Sprite lari kiri
                }
                break;
        }
        return null; // Mengembalikan null jika tidak ada sprite yang cocok (seharusnya tidak terjadi)
    }

    // --- Getters untuk akses dari collision checker dan komponen lain ---

    /**
     * Mendapatkan posisi X pemain di layar.
     * @return Posisi X pemain.
     */
    public int getX() { return model.getX(); }

    /**
     * Mendapatkan posisi Y pemain di layar.
     * @return Posisi Y pemain.
     */
    public int getY() { return model.getY(); }

    /**
     * Mendapatkan kecepatan gerakan pemain.
     * @return Kecepatan pemain.
     */
    public int getSpeed() { return model.getSpeed(); }

    /**
     * Mendapatkan arah gerakan pemain saat ini.
     * @return Arah gerakan pemain ("up", "down", "left", "right").
     */
    public String getDirection() { return model.getDirection(); }

    /**
     * Mendapatkan area solid (hitbox) pemain untuk deteksi tabrakan.
     * @return Objek Rectangle yang merepresentasikan area solid pemain.
     */
    public Rectangle getSolidArea() { return model.getSolidArea(); }

    /**
     * Memeriksa apakah pemain sedang dalam kondisi tabrakan.
     * @return True jika terjadi tabrakan, false sebaliknya.
     */
    public boolean isCollisionOn() { return model.isCollisionOn(); }

    /**
     * Mengatur status tabrakan pemain.
     * @param collision Nilai boolean untuk status tabrakan.
     */
    public void setCollisionOn(boolean collision) { model.setCollisionOn(collision); }

    /**
     * Mereset status pemain ke nilai defaultnya, termasuk posisi awal di tengah layar.
     */
    public void resetPlayerState() {
        model.setDefaultValues(); // Mereset nilai-nilai default di model
        // Menetapkan kembali posisi pemain ke tengah layar.
        model.setX((screenWidth / 2) - (tileSize / 2));
        model.setY((screenHeight / 2) - (tileSize / 2));
    }
}