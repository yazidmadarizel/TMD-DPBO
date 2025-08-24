/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package view;

import java.awt.Graphics2D; // Diperlukan untuk objek grafis yang digunakan untuk menggambar
import java.awt.image.BufferedImage; // Diperlukan untuk gambar tile

/**
 * `TileView` adalah implementasi dari antarmuka `ITileView`.
 * Kelas ini bertanggung jawab untuk menampilkan tata letak peta berdasarkan
 * data ubin (gambar) dan nomor ubin yang diberikan. Ia akan menggambar
 * setiap ubin di posisi yang sesuai di layar.
 */
public class TileView implements ITileView {
    // Array yang berisi objek BufferedImage (gambar untuk setiap jenis ubin)
    private BufferedImage[] tileImages;

    private int[][] mapTileNum; // Array 2D yang merepresentasikan tata letak peta (nomor ubin)

    /**
     * Mengatur array objek `BufferedImage` (gambar ubin) yang akan digunakan oleh view.
     * Metode ini dipanggil oleh presenter untuk menyediakan data gambar ubin.
     * @param tileImages Array objek `BufferedImage`.
     */
    @Override
    public void setTileImages(BufferedImage[] tileImages) {
        this.tileImages = tileImages;
    }

    /**
     * Mengatur array 2D nomor ubin peta yang akan digunakan oleh view.
     * Metode ini dipanggil oleh presenter untuk menyediakan data layout peta.
     * @param mapTileNum Array 2D integer yang berisi nomor ubin untuk setiap lokasi di peta.
     */
    @Override
    public void setMapTileNumbers(int[][] mapTileNum) {
        this.mapTileNum = mapTileNum;
    }

    /**
     * Menggambar semua ubin peta di layar.
     * Metode ini mengiterasi melalui semua kolom dan baris di layar,
     * menentukan ubin mana yang harus digambar di setiap posisi, dan kemudian menggambarnya.
     *
     * @param g2 Objek `Graphics2D` tempat ubin-ubin akan digambar.
     * @param maxScreenCol Jumlah kolom ubin maksimal di layar.
     * @param maxScreenRow Jumlah baris ubin maksimal di layar.
     * @param tileSize Ukuran satu ubin dalam piksel (lebar dan tinggi).
     */
    @Override
    public void drawTiles(Graphics2D g2, int maxScreenCol, int maxScreenRow, int tileSize) {
        // Lakukan pengecekan null untuk memastikan data ubin dan peta sudah diatur
        if (tileImages == null || mapTileNum == null) {
            System.err.println("Data gambar ubin atau data peta belum diatur di TileView.");
            return; // Hentikan penggambaran jika data tidak lengkap
        }

        int col = 0; // Inisialisasi kolom saat ini
        int row = 0; // Inisialisasi baris saat ini
        int x = 0;   // Koordinat X untuk menggambar ubin
        int y = 0;   // Koordinat Y untuk menggambar ubin

        // Loop melalui setiap baris di layar
        while (row < maxScreenRow) {
            // Dapatkan nomor ubin dari data peta untuk posisi kolom dan baris saat ini
            int tileNum = mapTileNum[col][row];

            // Pastikan tileNum berada dalam batas array tileImages
            if (tileNum >= 0 && tileNum < tileImages.length) {
                // Gambar gambar ubin yang sesuai pada posisi (x, y) dengan ukuran tileSize
                g2.drawImage(tileImages[tileNum], x, y, tileSize, tileSize, null);
            } else {
                System.err.println("Nomor ubin tidak valid: " + tileNum + " pada [" + col + "][" + row + "]");
        
            }


            col++;       // Pindah ke kolom berikutnya
            x += tileSize; // Pindahkan posisi X ke kanan sejauh ukuran ubin

            // Jika sudah mencapai akhir kolom di layar
            if (col == maxScreenCol) {
                col = 0;     // Reset kolom ke 0
                x = 0;       // Reset posisi X ke awal baris
                row++;       // Pindah ke baris berikutnya
                y += tileSize; // Pindahkan posisi Y ke bawah sejauh ukuran ubin
            }
        }
    }
}