/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package model;

import java.awt.Rectangle;
import java.awt.image.BufferedImage; // Diperlukan untuk mendukung sprite pada Entity

public class Entity {
    // --- Properti Dasar Entitas ---
    public int x, y;             // Posisi X dan Y entitas di layar atau peta
    public int speed;            // Kecepatan pergerakan entitas
    public String direction;     // Arah gerakan saat ini (contoh: "up", "down", "left", "right")

    // --- Properti Kolisi (Tabrakan) ---
    public Rectangle solidArea;  // Area persegi untuk deteksi tabrakan (collision box)
    public boolean collisionOn = false; // Status apakah entitas sedang bertabrakan

    // --- Data Sprite (Gambar Animasi) ---
    // Gambar diam (idle/stop) untuk setiap arah
    public BufferedImage up_stop, down_stop, left_stop, right_stop;
    // Array gambar untuk animasi lari/gerak di setiap arah
    public BufferedImage[] upRunSprites, downRunSprites, rightRunSprites, leftRunSprites;

    // --- Kontrol Animasi ---
    public int spriteCounter = 0; // Penghitung untuk mengontrol kecepatan perubahan sprite
    public int spriteNum = 1;     // Indeks sprite saat ini dalam array (dimulai dari 1 untuk animasi lari, 0 untuk diam)

    // --- Konstruktor ---
    /**
     * Konstruktor untuk menginisialisasi properti dasar entitas.
     * @param x Posisi X awal entitas.
     * @param y Posisi Y awal entitas.
     * @param speed Kecepatan entitas.
     * @param direction Arah awal entitas.
     */
    public Entity(int x, int y, int speed, String direction) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.direction = direction;
        // Inisialisasi default solidArea; bisa ditimpa oleh subclass jika diperlukan.
        this.solidArea = new Rectangle(0, 0, 48, 48); // Contoh ukuran default
    }

    /**
     * Konstruktor default untuk kasus di mana nilai awal akan diatur nanti.
     */
    public Entity() {
        this.solidArea = new Rectangle(0, 0, 48, 48); // Contoh ukuran default
    }

    // --- Metode Getters (Pengambil Nilai) ---
    public Rectangle getBounds() {
        return solidArea; // Mengembalikan area batas untuk kolisi
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getSpeed() { return speed; }
    public String getDirection() { return direction; }
    public Rectangle getSolidArea() { return solidArea; }
    public boolean isCollisionOn() { return collisionOn; }
    public int getSpriteCounter() { return spriteCounter; }
    public int getSpriteNum() { return spriteNum; }

    public BufferedImage getUpStop() { return up_stop; }
    public BufferedImage getDownStop() { return down_stop; }
    public BufferedImage getLeftStop() { return left_stop; }
    public BufferedImage getRightStop() { return right_stop; }
    public BufferedImage[] getUpRunSprites() { return upRunSprites; }
    public BufferedImage[] getDownRunSprites() { return downRunSprites; }
    public BufferedImage[] getRightRunSprites() { return rightRunSprites; }
    public BufferedImage[] getLeftRunSprites() { return leftRunSprites; }

    // --- Metode Setters (Pengatur Nilai) ---
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
    public void setSpeed(int speed) { this.speed = speed; }
    public void setDirection(String direction) { this.direction = direction; }
    public void setSolidArea(Rectangle solidArea) { this.solidArea = solidArea; }
    public void setCollisionOn(boolean collisionOn) { this.collisionOn = collisionOn; }
    public void setSpriteCounter(int spriteCounter) { this.spriteCounter = spriteCounter; }
    public void setSpriteNum(int spriteNum) { this.spriteNum = spriteNum; }

    public void setUpStop(BufferedImage up_stop) { this.up_stop = up_stop; }
    public void setDownStop(BufferedImage down_stop) { this.down_stop = down_stop; }
    public void setLeftStop(BufferedImage left_stop) { this.left_stop = left_stop; }
    public void setRightStop(BufferedImage right_stop) { this.right_stop = right_stop; }
    public void setUpRunSprites(BufferedImage[] upRunSprites) { this.upRunSprites = upRunSprites; }
    public void setDownRunSprites(BufferedImage[] downRunSprites) { this.downRunSprites = downRunSprites; }
    public void setRightRunSprites(BufferedImage[] rightRunSprites) { this.rightRunSprites = rightRunSprites; }
    public void setLeftRunSprites(BufferedImage[] leftRunSprites) { this.leftRunSprites = leftRunSprites; }
}