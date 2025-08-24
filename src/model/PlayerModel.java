/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package model;

import java.awt.image.BufferedImage;

/**
 * Model untuk Player - menyimpan data dan state pemain.
 * Kelas ini tidak memiliki dependensi pada UI (User Interface) atau input handling,
 * menjadikannya murni sebagai representasi data dari pemain.
 * PlayerModel sekarang memiliki setters untuk setiap sprite.
 */
public class PlayerModel extends Entity { // PlayerModel mewarisi dari kelas Entity

    // --- Konstanta untuk Jumlah Sprite Animasi Lari ---
    private final int MAX_UP_RUN_SPRITES = 3;
    private final int MAX_DOWN_RUN_SPRITES = 3;
    private final int MAX_RIGHT_RUN_SPRITES = 3;
    private final int MAX_LEFT_RUN_SPRITES = 3;

    // Sprite individual untuk berhenti dan berlari
    // Deklarasikan variabelnya, tetapi tidak perlu inisialisasi gambarnya di sini.
    // Presenter yang akan mengisi ini.
    private BufferedImage upStop, downStop, leftStop, rightStop;
    private BufferedImage[] upRunSprites, downRunSprites, leftRunSprites, rightRunSprites;

    /**
     * Konstruktor default untuk PlayerModel.
     * Menginisialisasi array untuk menyimpan sprite animasi lari
     * dan mengatur nilai default pemain.
     */
    public PlayerModel() {
        super(); // Memanggil konstruktor kelas induk (Entity)

        // Menginisialisasi array BufferedImage untuk menyimpan sprite lari per arah.
        // Ukuran array adalah MAX_X_RUN_SPRITES + 1 untuk mengakomodasi indeks 0.
        upRunSprites = new BufferedImage[MAX_UP_RUN_SPRITES + 1];
        downRunSprites = new BufferedImage[MAX_DOWN_RUN_SPRITES + 1];
        rightRunSprites = new BufferedImage[MAX_RIGHT_RUN_SPRITES + 1];
        leftRunSprites = new BufferedImage[MAX_LEFT_RUN_SPRITES + 1];

        // Mengatur nilai-nilai awal atau default untuk pemain.
        setDefaultValues();
    }

    /**
     * Mengatur nilai-nilai default untuk properti pemain.
     * Ini termasuk kecepatan, arah awal, dan pengaturan area solid (collision box).
     */
    public void setDefaultValues() {
        speed = 4;
        direction = "down";
        spriteNum = 0;

        solidArea.x = 16;
        solidArea.y = 32;
        solidArea.width = 32;
        solidArea.height = 32;
    }

    // --- Metode Getters untuk Konstanta Sprite ---
    public int getMaxUpRunSprites() { return MAX_UP_RUN_SPRITES; }
    public int getMaxDownRunSprites() { return MAX_DOWN_RUN_SPRITES; }
    public int getMaxRightRunSprites() { return MAX_RIGHT_RUN_SPRITES; }
    public int getMaxLeftRunSprites() { return MAX_LEFT_RUN_SPRITES; }

    // --- Getters dan Setters untuk Sprite Individual ---
    public BufferedImage getUpStop() { return upStop; }
    public void setUpStop(BufferedImage upStop) { this.upStop = upStop; }

    public BufferedImage getDownStop() { return downStop; }
    public void setDownStop(BufferedImage downStop) { this.downStop = downStop; }

    public BufferedImage getLeftStop() { return leftStop; }
    public void setLeftStop(BufferedImage leftStop) { this.leftStop = leftStop; }

    public BufferedImage getRightStop() { return rightStop; }
    public void setRightStop(BufferedImage rightStop) { this.rightStop = rightStop; }

    // Getters untuk array sprite (Presenter akan mengisi elemen-elemen ini)
    public BufferedImage[] getUpRunSprites() { return upRunSprites; }
    public BufferedImage[] getDownRunSprites() { return downRunSprites; }
    public BufferedImage[] getLeftRunSprites() { return leftRunSprites; }
    public BufferedImage[] getRightRunSprites() { return rightRunSprites; }


    // --- Metode Pergerakan Pemain (tetap sama) ---
    public void moveUp() { y -= speed; }
    public void moveDown() { y += speed; }
    public void moveLeft() { x -= speed; }
    public void moveRight() { x += speed; }

    // --- Metode Kontrol Animasi Sprite (tetap sama) ---
    /**
     * Menambah nilai penghitung sprite. Digunakan untuk mengontrol
     * frekuensi perubahan frame animasi.
     */
    public void incrementSpriteCounter() { spriteCounter++; }

    /**
     * Mereset penghitung sprite ke nol.
     */
    public void resetSpriteCounter() { spriteCounter = 0; }

    /**
     * Mengubah ke frame sprite animasi berikutnya berdasarkan arah saat ini.
     * Setelah mencapai frame terakhir untuk arah tertentu, akan kembali ke frame pertama.
     * @param currentDirection Arah gerakan pemain saat ini ("up", "down", "left", "right").
     */
    public void nextSpriteFrame(String currentDirection) {
        switch(currentDirection) {
            case "up":
                spriteNum++;
                if (spriteNum > MAX_UP_RUN_SPRITES) spriteNum = 1;
                break;
            case "down":
                spriteNum++;
                if (spriteNum > MAX_DOWN_RUN_SPRITES) spriteNum = 1;
                break;
            case "right":
                spriteNum++;
                if (spriteNum > MAX_RIGHT_RUN_SPRITES) spriteNum = 1;
                break;
            case "left":
                spriteNum++;
                if (spriteNum > MAX_LEFT_RUN_SPRITES) spriteNum = 1;
                break;
        }
    }

    /**
     * Mengatur nomor sprite ke 0, yang biasanya merepresentasikan
     * gambar pemain dalam keadaan diam (idle).
     */
    public void setIdleSprite() {
        spriteNum = 0;
    }
}