/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package presenter;

import view.TileView; // Mengimpor antarmuka tampilan untuk ubin
import view.GameScreen; // Mengimpor GameScreen untuk mendapatkan dimensi layar
import java.awt.Graphics2D; // Diperlukan untuk menggambar grafis

import model.TileModel; // Mengimpor model data untuk ubin

/**
 * TilePresenter bertindak sebagai perantara antara TileModel (data ubin dan peta)
 * dan ITileView (tampilan ubin). Ia mengoordinasikan pemuatan data,
 * memperbarui tampilan, dan menginstruksikan view untuk menggambar peta.
 */
public class TilePresenter {
    private TileModel model; // Referensi ke model data ubin
    private TileView view;  // Referensi ke antarmuka tampilan ubin
    private GameScreen gp;   // Referensi ke GameScreen untuk mengakses dimensi layar dan ukuran ubin

    /**
     * Konstruktor untuk TilePresenter.
     * Menginisialisasi presenter dengan model, view, dan referensi GameScreen.
     *
     * @param model Objek TileModel yang berisi data ubin dan peta.
     * @param view Objek ITileView yang bertanggung jawab menampilkan ubin.
     * @param gp Objek GameScreen untuk mendapatkan dimensi layar dan ukuran ubin.
     */
    public TilePresenter(TileModel model, TileView view, GameScreen gp) {
        this.model = model;
        this.view = view;
        this.gp = gp;
        // this.model.setPresenter(this); // Baris ini dihapus karena model tidak lagi memiliki referensi presenter
    }

    /**
     * Menginisialisasi sistem ubin.
     * Metode ini meminta model untuk memuat data gambar ubin dan data layout peta.
     * Presenter menyediakan callback (Runnable) yang akan dieksekusi setelah model selesai memuat data.
     */
    public void initializeTileSystem() {
        // Meminta model untuk memuat gambar ubin dan propertinya,
        // dan menyediakan Runnable untuk dijalankan setelah selesai.
        model.loadTileData(() -> {
            // Logika yang sebelumnya ada di onTileDataLoaded() dipindahkan ke sini
            view.setTileImages(model.getTileImages());

        });

        // Meminta model untuk memuat data peta dari file,
        // dan menyediakan Runnable untuk dijalankan setelah selesai.
        model.loadMapData("/assets/map/map.txt", () -> {
            // Logika yang sebelumnya ada di onMapDataLoaded() dipindahkan ke sini
            view.setMapTileNumbers(model.getMapTileNum());
        });
    }

    /**
     * Menginstruksikan view untuk menggambar ubin-ubin peta.
     * Presenter meneruskan dimensi layar dan ukuran ubin yang diperlukan oleh view.
     *
     * @param g2 Objek Graphics2D yang digunakan untuk menggambar.
     */
    public void draw(Graphics2D g2) {
        // Presenter memberi tahu view untuk menggambar, meneruskan dimensi layar yang diperlukan
        view.drawTiles(g2, gp.maxScreenCol, gp.maxScreenRow, gp.tileSize);
    }

    /**
     * Mengembalikan objek TileModel yang digunakan oleh presenter ini.
     * Berguna untuk modul lain yang mungkin perlu mengakses data ubin secara langsung (misalnya CollisionChecker).
     *
     * @return Objek TileModel.
     */
    public TileModel getTileModel() {
        return this.model;
    }
}