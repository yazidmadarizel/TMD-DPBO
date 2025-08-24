/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package presenter;

import java.awt.Rectangle; // Diperlukan untuk objek area tabrakan

import model.Entity;
import model.TileModel;

public class CollisionManager {
    // Properti yang dibutuhkan untuk melakukan pengecekan kolisi.
    // Properti ini kini di-inject melalui konstruktor untuk decoupling.
    private int tileSize;           // Ukuran satu ubin (tile) dalam piksel
    private int maxScreenCol;       // Jumlah kolom ubin maksimal di layar
    private int maxScreenRow;       // Jumlah baris ubin maksimal di layar
    private TileModel tileModel;    // Referensi ke TileModel yang menyediakan data ubin peta

    /**
     * Konstruktor untuk CollisionManager.
     * Menerima semua dependensi yang dibutuhkan untuk melakukan pengecekan kolisi.
     * Ini meningkatkan modularitas dan kemudahan pengujian, sejalan dengan prinsip MVP.
     *
     * @param tileSize Ukuran setiap ubin.
     * @param maxScreenCol Jumlah kolom ubin di layar.
     * @param maxScreenRow Jumlah baris ubin di layar.
     * @param tileModel Objek TileModel yang berisi informasi tentang ubin peta.
     */
    public CollisionManager(int tileSize, int maxScreenCol, int maxScreenRow, TileModel tileModel) {
        this.tileSize = tileSize;
        this.maxScreenCol = maxScreenCol;
        this.maxScreenRow = maxScreenRow;
        this.tileModel = tileModel; // Injeksi TileModel sebagai dependensi
    }

    /**
     * Melakukan pengecekan kolisi antara entitas (misalnya, pemain atau objek NPC)
     * dan ubin-ubin di peta. Ini memodifikasi status 'collisionOn' pada entitas.
     *
     * @param entity Objek Entity yang akan dicek kolisisnya.
     */
    public void checkTile(Entity entity) {
        // Menghitung koordinat batas area padat (solid area) entitas
        int entityLeftX = entity.x + entity.solidArea.x;
        int entityRightX = entity.x + entity.solidArea.x + entity.solidArea.width;
        int entityTopY = entity.y + entity.solidArea.y;
        int entityBottomY = entity.y + entity.solidArea.y + entity.solidArea.height;

        // Menghitung kolom dan baris ubin yang ditempati oleh area padat entitas
        int entityLeftCol = entityLeftX / tileSize;
        int entityRightCol = entityRightX / tileSize;
        int entityTopRow = entityTopY / tileSize;
        int entityBottomRow = entityBottomY / tileSize;

        int tileNum1, tileNum2; // Variabel untuk menyimpan nomor ubin yang akan diperiksa

        // Mengambil array status kolisi dari TileModel
        boolean[] tileCollisions = tileModel.getTileCollisions();
        int[][] mapTileNum = tileModel.getMapTileNum();

        // Memeriksa kolisi berdasarkan arah pergerakan entitas
        switch(entity.direction) {
            case "up":
                // Menghitung baris ubin di atas entitas setelah bergerak
                entityTopRow = (entityTopY - entity.speed) / tileSize;
                // Memastikan koordinat berada dalam batas layar yang valid
                if (entityTopRow >= 0 && entityLeftCol >= 0 && entityRightCol < maxScreenCol) {
                    // Mengambil nomor ubin yang berpotensi bertabrakan dari TileModel
                    tileNum1 = mapTileNum[entityLeftCol][entityTopRow];
                    tileNum2 = mapTileNum[entityRightCol][entityTopRow];
                    // Jika salah satu ubin memiliki properti kolisi, set collisionOn entitas menjadi true
                    if (tileCollisions[tileNum1] || tileCollisions[tileNum2]) {
                        entity.collisionOn = true;
                    }
                }
                break;

            case "down":
                // Menghitung baris ubin di bawah entitas setelah bergerak
                entityBottomRow = (entityBottomY + entity.speed) / tileSize;
                // Memastikan koordinat berada dalam batas layar yang valid
                if (entityBottomRow < maxScreenRow && entityLeftCol >= 0 && entityRightCol < maxScreenCol) {
                    // Mengambil nomor ubin yang berpotensi bertabrakan dari TileModel
                    tileNum1 = mapTileNum[entityLeftCol][entityBottomRow];
                    tileNum2 = mapTileNum[entityRightCol][entityBottomRow];
                    // Jika salah satu ubin memiliki properti kolisi, set collisionOn entitas menjadi true
                    if (tileCollisions[tileNum1] || tileCollisions[tileNum2]) {
                        entity.collisionOn = true;
                    }
                }
                break;

            case "left":
                // Menghitung kolom ubin di kiri entitas setelah bergerak
                entityLeftCol = (entityLeftX - entity.speed) / tileSize;
                // Memastikan koordinat berada dalam batas layar yang valid
                if (entityLeftCol >= 0 && entityTopRow >= 0 && entityBottomRow < maxScreenRow) {
                    // Mengambil nomor ubin yang berpotensi bertabrakan dari TileModel
                    tileNum1 = mapTileNum[entityLeftCol][entityTopRow];
                    tileNum2 = mapTileNum[entityLeftCol][entityBottomRow];
                    // Jika salah satu ubin memiliki properti kolisi, set collisionOn entitas menjadi true
                    if (tileCollisions[tileNum1] || tileCollisions[tileNum2]) {
                        entity.collisionOn = true;
                    }
                }
                break;

            case "right":
                // Menghitung kolom ubin di kanan entitas setelah bergerak
                entityRightCol = (entityRightX + entity.speed) / tileSize;
                // Memastikan koordinat berada dalam batas layar yang valid
                if (entityRightCol < maxScreenCol && entityTopRow >= 0 && entityBottomRow < maxScreenRow) {
                    // Mengambil nomor ubin yang berpotensi bertabrakan dari TileModel
                    tileNum1 = mapTileNum[entityRightCol][entityTopRow];
                    tileNum2 = mapTileNum[entityRightCol][entityBottomRow];
                    // Jika salah satu ubin memiliki properti kolisi, set collisionOn entitas menjadi true
                    if (tileCollisions[tileNum1] || tileCollisions[tileNum2]) {
                        entity.collisionOn = true;
                    }
                }
                break;
        }
    }

    /**
     * Melakukan pengecekan kolisi antara pemain (diwakili oleh PlayerPresenter)
     * dan ubin-ubin di peta. Metode ini mengilustrasikan bagaimana CollisionManager
     * berinteraksi dengan Presenter lain dalam pola MVP.
     *
     * @param playerPresenter Objek PlayerPresenter yang akan dicek kolisisnya.
     */
    public void checkTile(PlayerPresenter playerPresenter) {
        // Mengambil properti yang relevan dari PlayerPresenter
        int x = playerPresenter.getX();
        int y = playerPresenter.getY();
        int speed = playerPresenter.getSpeed();
        String direction = playerPresenter.getDirection();
        Rectangle solidArea = playerPresenter.getSolidArea();

        // Menghitung koordinat batas area padat (solid area) pemain
        int entityLeftX = x + solidArea.x;
        int entityRightX = x + solidArea.x + solidArea.width;
        int entityTopY = y + solidArea.y;
        int entityBottomY = y + solidArea.y + solidArea.height;

        // Menghitung kolom dan baris ubin yang ditempati oleh area padat pemain
        int entityLeftCol = entityLeftX / tileSize;
        int entityRightCol = entityRightX / tileSize;
        int entityTopRow = entityTopY / tileSize;
        int entityBottomRow = entityBottomY / tileSize;

        int tileNum1, tileNum2; // Variabel untuk menyimpan nomor ubin yang akan diperiksa

        // Mengambil array status kolisi dari TileModel
        boolean[] tileCollisions = tileModel.getTileCollisions();
        int[][] mapTileNum = tileModel.getMapTileNum();

        // Memeriksa kolisi berdasarkan arah pergerakan pemain
        switch(direction) {
            case "up":
                // Menghitung baris ubin di atas pemain setelah bergerak
                entityTopRow = (entityTopY - speed) / tileSize;
                // Memastikan koordinat berada dalam batas layar yang valid
                if (entityTopRow >= 0 && entityLeftCol >= 0 && entityRightCol < maxScreenCol) {
                    // Mengambil nomor ubin yang berpotensi bertabrakan dari TileModel
                    tileNum1 = mapTileNum[entityLeftCol][entityTopRow];
                    tileNum2 = mapTileNum[entityRightCol][entityTopRow];
                    // Jika salah satu ubin memiliki properti kolisi, set collisionOn pemain menjadi true
                    if (tileCollisions[tileNum1] || tileCollisions[tileNum2]) {
                        playerPresenter.setCollisionOn(true);
                    }
                }
                break;

            case "down":
                // Menghitung baris ubin di bawah pemain setelah bergerak
                entityBottomRow = (entityBottomY + speed) / tileSize;
                // Memastikan koordinat berada dalam batas layar yang valid
                if (entityBottomRow < maxScreenRow && entityLeftCol >= 0 && entityRightCol < maxScreenCol) {
                    // Mengambil nomor ubin yang berpotensi bertabrakan dari TileModel
                    tileNum1 = mapTileNum[entityLeftCol][entityBottomRow];
                    tileNum2 = mapTileNum[entityRightCol][entityBottomRow];
                    // Jika salah satu ubin memiliki properti kolisi, set collisionOn pemain menjadi true
                    if (tileCollisions[tileNum1] || tileCollisions[tileNum2]) {
                        playerPresenter.setCollisionOn(true);
                    }
                }
                break;

            case "left":
                // Menghitung kolom ubin di kiri pemain setelah bergerak
                entityLeftCol = (entityLeftX - speed) / tileSize;
                // Memastikan koordinat berada dalam batas layar yang valid
                if (entityLeftCol >= 0 && entityTopRow >= 0 && entityBottomRow < maxScreenRow) {
                    // Mengambil nomor ubin yang berpotensi bertabrakan dari TileModel
                    tileNum1 = mapTileNum[entityLeftCol][entityTopRow];
                    tileNum2 = mapTileNum[entityLeftCol][entityBottomRow];
                    // Jika salah satu ubin memiliki properti kolisi, set collisionOn pemain menjadi true
                    if (tileCollisions[tileNum1] || tileCollisions[tileNum2]) {
                        playerPresenter.setCollisionOn(true);
                    }
                }
                break;

            case "right":
                // Menghitung kolom ubin di kanan pemain setelah bergerak
                entityRightCol = (entityRightX + speed) / tileSize;
                // Memastikan koordinat berada dalam batas layar yang valid
                if (entityRightCol < maxScreenCol && entityTopRow >= 0 && entityBottomRow < maxScreenRow) {
                    // Mengambil nomor ubin yang berpotensi bertabrakan dari TileModel
                    tileNum1 = mapTileNum[entityRightCol][entityTopRow];
                    tileNum2 = mapTileNum[entityRightCol][entityBottomRow];
                    // Jika salah satu ubin memiliki properti kolisi, set collisionOn pemain menjadi true
                    if (tileCollisions[tileNum1] || tileCollisions[tileNum2]) {
                        playerPresenter.setCollisionOn(true);
                    }
                }
                break;
        }
    }

    /**
     * Memeriksa apakah ada tabrakan antara bola dan keranjang.
     * Metode ini independen dari TileModel karena melibatkan dua objek dengan batas area.
     *
     * @param ballBounds Batas area bola (Rectangle).
     * @param basketBounds Batas area keranjang (Rectangle).
     * @return true jika terjadi tabrakan, false jika tidak.
     */
    public boolean checkBallBasketCollision(Rectangle ballBounds, Rectangle basketBounds) {
        // Menggunakan metode intersects() dari kelas Rectangle untuk mendeteksi tumpang tindih
        return ballBounds.intersects(basketBounds);
    }
}