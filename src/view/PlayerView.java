/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package view;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * `PlayerView` adalah implementasi dari antarmuka `IPlayerView`.
 * Kelas ini bertanggung jawab untuk merender (menggambar) visual pemain di layar permainan
 * dan memuat semua gambar sprite yang diperlukan untuk animasi pemain.
 * Kelas ini **tidak memiliki logika bisnis**, hanya berfokus pada aspek rendering.
 */
public class PlayerView implements IPlayerView {

    /**
     * Merender (menggambar) pemain di layar menggunakan sprite yang diberikan.
     * Gambar pemain akan diskalakan menjadi 1.5 kali ukuran tile.
     *
     * @param g2 Objek `Graphics2D` tempat pemain akan digambar.
     * @param x Koordinat X posisi pemain di layar.
     * @param y Koordinat Y posisi pemain di layar.
     * @param sprite Objek `BufferedImage` yang merupakan gambar (frame sprite) pemain yang akan digambar saat ini.
     * @param tileSize Ukuran satu ubin (tile) dalam piksel, digunakan untuk penskalaan gambar pemain.
     */
    @Override
    public void renderPlayer(Graphics2D g2, int x, int y, BufferedImage sprite, int tileSize) {
        if (sprite != null) {
            int scaledWidth = (int) (tileSize * 1.5);
            int scaledHeight = (int) (tileSize * 1.5);
            g2.drawImage(sprite, x, y, scaledWidth, scaledHeight, null);
        }
    }

    /**
     * Memuat semua sprite (gambar animasi) pemain.
     * Metode ini sekarang mengembalikan koleksi sprite yang dimuat.
     * View hanya bertanggung jawab untuk memuat dari file, bukan menyimpan di model.
     *
     * @return Sebuah array 2D dari BufferedImage yang merepresentasikan semua sprite pemain.
     * Struktur array: [arah][jenis_sprite]
     * Arah: 0=RIGHT, 1=UP, 2=DOWN, 3=LEFT
     * Jenis Sprite: 0=Stop, 1=Run1, 2=Run2, 3=Run3
     */
    @Override
    public BufferedImage[][] loadPlayerSprites() {

        BufferedImage[][] allSprites = new BufferedImage[4][4];

        try {
            // Memuat sprite untuk arah KANAN (Indeks 0)
            allSprites[0][0] = ImageIO.read(getClass().getResourceAsStream("/assets/player/right_0.png")); // RightStop
            allSprites[0][1] = ImageIO.read(getClass().getResourceAsStream("/assets/player/right_1.png")); // RightRun 1
            allSprites[0][2] = ImageIO.read(getClass().getResourceAsStream("/assets/player/right_2.png")); // RightRun 2
            allSprites[0][3] = ImageIO.read(getClass().getResourceAsStream("/assets/player/right_3.png")); // RightRun 3

            // Memuat sprite untuk arah ATAS (Indeks 1)
            allSprites[1][0] = ImageIO.read(getClass().getResourceAsStream("/assets/player/up_0.png")); // UpStop
            allSprites[1][1] = ImageIO.read(getClass().getResourceAsStream("/assets/player/up_1.png")); // UpRun 1
            allSprites[1][2] = ImageIO.read(getClass().getResourceAsStream("/assets/player/up_2.png")); // UpRun 2
            allSprites[1][3] = ImageIO.read(getClass().getResourceAsStream("/assets/player/up_3.png")); // UpRun 3

            // Memuat sprite untuk arah BAWAH (Indeks 2)
            allSprites[2][0] = ImageIO.read(getClass().getResourceAsStream("/assets/player/down_0.png")); // DownStop
            allSprites[2][1] = ImageIO.read(getClass().getResourceAsStream("/assets/player/down_1.png")); // DownRun 1
            allSprites[2][2] = ImageIO.read(getClass().getResourceAsStream("/assets/player/down_2.png")); // DownRun 2
            allSprites[2][3] = ImageIO.read(getClass().getResourceAsStream("/assets/player/down_3.png")); // DownRun 3

            // Memuat sprite untuk arah KIRI (Indeks 3)
            allSprites[3][0] = ImageIO.read(getClass().getResourceAsStream("/assets/player/left_0.png")); // LeftStop
            allSprites[3][1] = ImageIO.read(getClass().getResourceAsStream("/assets/player/left_1.png")); // LeftRun 1
            allSprites[3][2] = ImageIO.read(getClass().getResourceAsStream("/assets/player/left_2.png")); // LeftRun 2
            allSprites[3][3] = ImageIO.read(getClass().getResourceAsStream("/assets/player/left_3.png")); // LeftRun 3

        } catch (IOException e) {
            e.printStackTrace();

            return null;
        }
        return allSprites;
    }
}