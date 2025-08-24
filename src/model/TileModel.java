/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package model;

import javax.imageio.ImageIO; // Diperlukan untuk membaca file gambar

import java.awt.image.BufferedImage; // Diperlukan untuk gambar tile
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * Model untuk Tile (ubin) dalam permainan.
 * Bertanggung jawab untuk memuat data ubin (gambar dan properti kolisi)
 * serta memuat layout peta dari file teks.
 * Kelas ini berfungsi sebagai penampung data untuk presenter dan view.
 */
public class TileModel {
    // Array of BufferedImage to store tile images
    private BufferedImage[] tileImages;

    // Array of booleans to store collision status for each tile type
    private boolean[] tileCollisions;

    private int[][] mapTileNum; // Array 2D yang merepresentasikan layout peta dengan nomor ubin

    // Menyimpan dimensi peta untuk digunakan saat memuat peta
    private int maxMapCol;
    private int maxMapRow;

    /**
     * Konstruktor untuk TileModel.
     *
     * @param maxCol Jumlah kolom maksimal di peta.
     * @param maxRow Jumlah baris maksimal di peta.
     */
    public TileModel(int maxCol, int maxRow) {
        this.maxMapCol = maxCol;
        this.maxMapRow = maxRow;

        // Menginisialisasi array untuk gambar dan status kolisi
        // Ukuran 13 untuk 0-12 jenis ubin
        tileImages = new BufferedImage[13];
        tileCollisions = new boolean[13];

        // Menginisialisasi array 2D untuk peta berdasarkan dimensi yang diterima
        mapTileNum = new int[maxMapCol][maxMapRow];
    }

    /**
     * Mengembalikan array yang berisi semua gambar ubin yang tersedia.
     *
     * @return Array BufferedImage dari gambar ubin.
     */
    public BufferedImage[] getTileImages() {
        return tileImages;
    }

    /**
     * Mengembalikan array yang berisi status kolisi untuk setiap jenis ubin.
     *
     * @return Array boolean dari status kolisi ubin.
     */
    public boolean[] getTileCollisions() {
        return tileCollisions;
    }

    /**
     * Mengembalikan array 2D yang merepresentasikan tata letak peta
     * dengan nomor identifikasi ubin.
     *
     * @return Array 2D integer dari nomor ubin peta.
     */
    public int[][] getMapTileNum() {
        return mapTileNum;
    }

    /**
     * Memuat data ubin, termasuk gambar dan properti kolisi.
     * Setiap jenis ubin diberi indeks tertentu.
     *
     * @param onComplete Aksi yang akan dijalankan setelah data ubin berhasil dimuat.
     */
    public void loadTileData(Runnable onComplete) {
        try {
            // Inisialisasi dan memuat gambar serta mengatur status kolisi untuk setiap jenis ubin.
            // Ubin lantai (floor)
            tileImages[0] = ImageIO.read(getClass().getResourceAsStream("/assets/tiles/floor_1.png"));
            tileCollisions[0] = false;

            tileImages[1] = ImageIO.read(getClass().getResourceAsStream("/assets/tiles/floor_2.png"));
            tileCollisions[1] = false;

            tileImages[2] = ImageIO.read(getClass().getResourceAsStream("/assets/tiles/floor_3.png"));
            tileCollisions[2] = false;

            tileImages[3] = ImageIO.read(getClass().getResourceAsStream("/assets/tiles/floor_4.png"));
            tileCollisions[3] = false;

            tileImages[4] = ImageIO.read(getClass().getResourceAsStream("/assets/tiles/floor_5.png"));
            tileCollisions[4] = false;

            tileImages[5] = ImageIO.read(getClass().getResourceAsStream("/assets/tiles/floor_6.png"));
            tileCollisions[5] = false;

            tileImages[6] = ImageIO.read(getClass().getResourceAsStream("/assets/tiles/floor_7.png"));
            tileCollisions[6] = false;

            tileImages[7] = ImageIO.read(getClass().getResourceAsStream("/assets/tiles/floor_8.png"));
            tileCollisions[7] = false;

            tileImages[8] = ImageIO.read(getClass().getResourceAsStream("/assets/tiles/floor_9.png"));
            tileCollisions[8] = false;

            // Ubin dinding (wall) - memiliki kolisi
            tileImages[9] = ImageIO.read(getClass().getResourceAsStream("/assets/tiles/wall_1.png"));
            tileCollisions[9] = true; // Ubin ini menyebabkan kolisi

            tileImages[10] = ImageIO.read(getClass().getResourceAsStream("/assets/tiles/wall_2.png"));
            tileCollisions[10] = true; // Ubin ini menyebabkan kolisi

            // Ubin jalan (road) - memiliki kolisi
            tileImages[11] = ImageIO.read(getClass().getResourceAsStream("/assets/tiles/road_1.png"));
            tileCollisions[11] = true; // Ubin ini menyebabkan kolisi

            tileImages[12] = ImageIO.read(getClass().getResourceAsStream("/assets/tiles/road_2.png"));
            tileCollisions[12] = true; // Ubin ini menyebabkan kolisi

            // Jalankan aksi setelah data ubin berhasil dimuat
            if (onComplete != null) {
                onComplete.run();
            }
        } catch (IOException e) {
            // Menangani kesalahan jika ada masalah saat memuat gambar ubin
            e.printStackTrace(); // Cetak jejak stack error
        }
    }

    /**
     * Memuat data peta dari file teks.
     * File teks berisi angka-angka yang merepresentasikan jenis ubin di setiap lokasi.
     *
     * @param filePath Path ke file teks peta (misalnya "/maps/map01.txt").
     * @param onComplete Aksi yang akan dijalankan setelah data peta berhasil dimuat.
     */
    public void loadMapData(String filePath, Runnable onComplete) {
        try {
            // Membaca file peta dari resources aplikasi
            InputStream is = getClass().getResourceAsStream(filePath);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            int col = 0; // Kolom saat ini
            int row = 0; // Baris saat ini

            // Membaca data peta baris demi baris dan kolom demi kolom
            while (col < maxMapCol && row < maxMapRow) {
                String line = br.readLine(); // Membaca satu baris dari file

                while(col < maxMapCol) {
                    // Memisahkan angka-angka dalam baris berdasarkan spasi
                    String[] numbers = line.split(" ");
                    // Mengonversi string angka menjadi integer
                    int num = Integer.parseInt(numbers[col]);
                    // Menyimpan nomor ubin ke dalam array mapTileNum
                    mapTileNum[col][row] = num;
                    col++; // Pindah ke kolom berikutnya
                }
                // Jika sudah mencapai akhir kolom, reset kolom dan pindah ke baris berikutnya
                if(col == maxMapCol){
                    col = 0;
                    row++;
                }
            }
            br.close(); // Tutup BufferedReader

            // Jalankan aksi setelah data peta berhasil dimuat
            if (onComplete != null) {
                onComplete.run();
            }
        } catch (Exception e) {
            // Menangani kesalahan jika ada masalah saat memuat data peta
            e.printStackTrace(); // Cetak jejak stack error
        }
    }
}