/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package view;

import java.awt.Color;         // Untuk pengaturan warna
import java.awt.Dimension;     // Untuk mengatur ukuran panel
import java.awt.Font;          // Untuk pengaturan font teks
import java.awt.Graphics;      // Kelas dasar untuk menggambar
import java.awt.Graphics2D;    // Kelas untuk menggambar grafis 2D
import java.awt.event.MouseEvent; // Untuk event mouse
import java.awt.event.MouseListener; // Antarmuka untuk mendengarkan event mouse
import java.util.ArrayList;    // Untuk daftar dinamis
import java.util.List;         // Antarmuka List

import javax.swing.JPanel;     // Kelas dasar untuk komponen UI

// IMPORTS UNTUK MVP (Presenter)
import presenter.GamePresenter; // Mengimpor GamePresenter, yang merupakan controller/presenter untuk game
import presenter.InputManager; // Penanganan input keyboard

/**
 * GameScreen adalah JPanel yang berfungsi sebagai tampilan utama (View) untuk permainan.
 * Ia bertanggung jawab untuk mengatur dimensi layar, mengelola game loop,
 * menangani input pengguna (melalui InputManager dan MouseListener),
 * dan menggambar semua elemen game berdasarkan data yang disediakan oleh Presenter.
 */
public class GameScreen extends JPanel implements Runnable, MouseListener {

    // PENGATURAN LAYAR (properti visual View)
    final int originalTileSize = 16; // Ukuran asli satu tile (ubin) dalam piksel
    final int scale = 3;             // Faktor skala untuk ukuran tile
    public final int tileSize = originalTileSize * scale; // Ukuran tile setelah diskalakan (contoh: 16 * 3 = 48 piksel)
    public final int maxScreenCol = 16; // Jumlah kolom tile maksimal di layar
    public final int maxScreenRow = 12; // Jumlah baris tile maksimal di layar
    public final int screenWidth = tileSize * maxScreenCol; // Lebar layar permainan dalam piksel
    public final int screenHeight = tileSize * maxScreenRow; // Tinggi layar permainan dalam piksel
    public int FPS = 60; // Frame per Second (kecepatan game loop), properti View untuk game loop

    // Referensi ke Presenter utama
    private GamePresenter gamePresenter; // Referensi ke GamePresenter yang mengelola logika game ini
    
    // Utilitas yang dibutuhkan View untuk input
    public InputManager keyH; // Objek untuk menangani input keyboard

    // THREAD GAME
    public Thread gameThread; // Thread terpisah untuk menjalankan game loop

    // --- HANYA SATU KONSTRUKTOR ---
    /**
     * Konstruktor untuk GameScreen.
     * Mengatur properti dasar JPanel, menambahkan listener input,
     * dan menginisialisasi InputManager.
     * GamePresenter akan diatur nanti melalui metode `setGamePresenter`.
     *
     * @param onExitCallback Callback yang akan dipanggil saat game berakhir (saat ini tidak langsung digunakan di sini).
     */
    public GameScreen(Runnable onExitCallback) {
        this.setName(MainFrame.GAME_SCREEN_KEY); // Mengatur nama panel untuk identifikasi di MainFrame
        this.setPreferredSize(new Dimension(screenWidth, screenHeight)); // Mengatur ukuran panel
        this.setBackground(Color.black); // Mengatur warna latar belakang
        this.setDoubleBuffered(true);    // Mengaktifkan double buffering untuk rendering yang lebih mulus

        this.keyH = new InputManager(); // Menginisialisasi InputManager
        
        // PENTING: Inisialisasi GamePresenter Dihapus dari konstruktor GameScreen.
        // Adalah tanggung jawab kelas App untuk membuat GamePresenter dan menginjeksikannya di sini.
        // Baris yang dikomentari di bawah ini tidak benar untuk arsitektur MVP yang diperbarui.
        /*
        this.gamePresenter = new GamePresenter(
            null, // GameScoreManager akan diinisialisasi di App dan diteruskan ke GamePresenter melalui App
            null, // App controller akan diinisialisasi di App dan diteruskan
            this, // Ini adalah GameScreen itu sendiri
            this.keyH,
            this.cChecker
        );
        */
        // GameScreen seharusnya *menerima* presenternya, bukan membuatnya.

        this.addKeyListener(this.keyH); // Menambahkan InputManager sebagai KeyListener
        this.setFocusable(true);        // Memungkinkan panel untuk menerima fokus keyboard
        this.addMouseListener(this);    // Menambahkan MouseListener untuk event klik mouse
    }

    // --- METODE BARU ---
    /**
     * Mengatur GamePresenter untuk GameScreen ini.
     * Metode ini dipanggil oleh kelas App untuk membuat tautan antara View dan Presenter.
     * @param presenter Instance GamePresenter yang mengelola GameScreen ini.
     */
    public void setGamePresenter(GamePresenter presenter) {
        this.gamePresenter = presenter;
    }
    // --- AKHIR METODE BARU ---

    /**
     * Memulai thread permainan.
     * Jika thread belum ada atau tidak berjalan, thread baru akan dibuat dan dimulai.
     * Panel juga akan meminta fokus untuk memastikan input keyboard berfungsi.
     */
    public void startGameThread() {
        if (gameThread == null || !gameThread.isAlive()) {
            gameThread = new Thread(this); // Buat thread baru dengan instance GameScreen ini
            gameThread.start();            // Mulai thread
            this.requestFocusInWindow();   // Meminta fokus keyboard pada panel ini
        }
    }

    /**
     * Metode `run` dari antarmuka Runnable, dieksekusi oleh `gameThread`.
     * Ini adalah inti dari game loop, yang secara teratur memperbarui logika game
     * dan menggambar ulang tampilan.
     */
    @Override
    public void run() {
        double drawInterval = 1000000000.0 / FPS; // Waktu dalam nanodetik per frame (misal: 1/60 detik)
        double delta = 0; // Akumulator waktu
        long lastTime = System.nanoTime(); // Waktu terakhir update/draw
        long currentTime;

        // Loop utama permainan
        while (gameThread != null && Thread.currentThread() == gameThread) {
            currentTime = System.nanoTime(); // Ambil waktu saat ini
            delta += (currentTime - lastTime) / drawInterval; // Hitung berapa banyak "interval gambar" yang telah berlalu
            lastTime = currentTime; // Perbarui waktu terakhir

            if (delta >= 1) { // Jika sudah saatnya untuk memperbarui dan menggambar
                // Panggil update pada Presenter
                if (gamePresenter != null) {
                    gamePresenter.updateGame(); // Presenter yang mengelola logika update game
                }
                repaint(); // Memanggil paintComponent untuk menggambar ulang layar
                delta--; // Kurangi delta untuk interval yang sudah diproses
            }
        }
    }

    /**
     * Callback yang dipanggil oleh GamePresenter ketika permainan berakhir.
     * Ini memastikan layar digambar ulang untuk menampilkan layar "GAME OVER".
     */
    public void onGameEnded() {
        repaint(); // Pastikan layar game over tergambar
    }

    /**
     * Metode `paintComponent` adalah tempat semua penggambaran grafis terjadi.
     * Dipanggil secara otomatis oleh sistem Swing saat `repaint()` dipanggil.
     *
     * @param g Objek Graphics yang dapat digunakan untuk menggambar.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Panggil implementasi superclass untuk membersihkan latar belakang
        Graphics2D g2 = (Graphics2D) g; // Konversi ke Graphics2D untuk fitur yang lebih canggih

        // Menggambar berdasarkan status game dari Presenter
        // Pastikan gamePresenter tidak null sebelum memanggil metodenya
        if (gamePresenter == null) {
            // Tangani kasus di mana presenter belum diatur (misalnya, selama pengaturan awal)
            // Atau lemparkan exception jika ini dianggap error kritis.
            return; 
        }

        int currentGameState = gamePresenter.getGameState(); // Ambil status game dari Presenter

        // Gambar tile, basket, player, lasso, skill balls menggunakan Presenter yang relevan
        if (gamePresenter.getTilePresenter() != null) gamePresenter.getTilePresenter().draw(g2);
        if (gamePresenter.getBasketPresenter() != null) gamePresenter.getBasketPresenter().draw(g2);

        // Menggambar semua bola skill menggunakan presenternya dari daftar di GamePresenter
        // Membuat salinan daftar untuk menghindari ConcurrentModificationException jika daftar diubah saat iterasi
        List<presenter.SkillBallPresenter> ballsToDraw = new ArrayList<>(gamePresenter.getSkillBalls());
        for (presenter.SkillBallPresenter ballPresenter : ballsToDraw) {
            if (ballPresenter != null) {
                ballPresenter.draw(g2); // Minta setiap bola skill presenter untuk menggambar dirinya
            }
        }
        
        if (gamePresenter.getPlayerPresenter() != null) gamePresenter.getPlayerPresenter().draw(g2);
        if (gamePresenter.getLassoPresenter() != null) gamePresenter.getLassoPresenter().draw(g2);

        // Gambar UI atau layar game over berdasarkan status game
        if (currentGameState == gamePresenter.playState) { // Jika dalam status bermain
            drawUI(g2); // Gambar antarmuka pengguna (skor, waktu, dll.)
        } else if (currentGameState == gamePresenter.gameOverState) { // Jika dalam status game over
            drawGameOverScreen(g2); // Gambar layar game over
        }
        g2.dispose(); // Melepaskan sumber daya grafis
    }
    
    /**
     * Menggambar elemen antarmuka pengguna (UI) seperti skor, jumlah bola, dan waktu.
     * @param g2 Objek Graphics2D untuk menggambar.
     */
    private void drawUI(Graphics2D g2) {
        // Pastikan gamePresenter tidak null sebelum mengakses datanya
        if (gamePresenter == null) return;

        g2.setColor(Color.WHITE); // Mengatur warna teks menjadi putih
        g2.setFont(new Font("Arial", Font.BOLD, 20)); // Mengatur font untuk teks UI

        // Menampilkan skor, diambil dari GamePresenter
        g2.drawString("Score: " + gamePresenter.getScore(), 20, 30); 
        // Menampilkan jumlah bola yang masuk keranjang, diambil dari GamePresenter
        g2.drawString("Balls: " + gamePresenter.getBallsInBasketCount(), 20, 60); 

        // Menampilkan sisa waktu, diambil dari GamePresenter
        int remainingSeconds = gamePresenter.getRemainingSeconds(); 
        g2.drawString("Time: " + remainingSeconds, 20, 90);

        // Menampilkan instruksi kontrol
        g2.drawString("WASD to move | SPACE to Menu", screenWidth - 350, 30);
    }

    /**
     * Menggambar layar "GAME OVER" saat permainan berakhir.
     * Menampilkan skor akhir dan jumlah bola yang dikumpulkan.
     * @param g2 Objek Graphics2D untuk menggambar.
     */
    private void drawGameOverScreen(Graphics2D g2) {
        // Pastikan gamePresenter tidak null
        if (gamePresenter == null) return;

        // Menggambar overlay transparan gelap di atas layar game
        g2.setColor(new Color(0, 0, 0, 150)); // Warna hitam dengan transparansi 150 (dari 255)
        g2.fillRect(0, 0, screenWidth, screenHeight);

        g2.setFont(new Font("Arial", Font.BOLD, 50)); // Font untuk teks "GAME OVER!"
        g2.setColor(Color.WHITE); // Warna teks putih
        String gameOverText = "GAME OVER!";
        int x = getXforCenteredText(gameOverText, g2); // Hitung posisi X untuk teks di tengah
        int y = screenHeight / 2 - tileSize * 2; // Posisi Y di tengah layar, sedikit ke atas
        g2.drawString(gameOverText, x, y); // Gambar teks "GAME OVER!"

        g2.setFont(new Font("Arial", Font.PLAIN, 30)); // Font untuk skor dan jumlah bola
        String scoreText = "Final Score: " + gamePresenter.getScore(); // Ambil skor akhir dari Presenter
        x = getXforCenteredText(scoreText, g2);
        y += tileSize * 1.5; // Geser ke bawah
        g2.drawString(scoreText, x, y);

        String ballsText = "Balls Collected: " + gamePresenter.getBallsInBasketCount(); // Ambil jumlah bola dari Presenter
        x = getXforCenteredText(ballsText, g2);
        y += tileSize; // Geser ke bawah lagi
        g2.drawString(ballsText, x, y);

        g2.setFont(new Font("Arial", Font.ITALIC, 20)); // Font untuk instruksi
        String instructionText = "Click anywhere to return to Main Menu";
        x = getXforCenteredText(instructionText, g2);
        y = screenHeight - tileSize * 2; // Posisi Y di bagian bawah layar
        g2.drawString(instructionText, x, y);
    }

    /**
     * Metode pembantu untuk menghitung posisi X agar teks berada di tengah layar.
     * @param text Teks yang akan dipusatkan.
     * @param g2 Objek Graphics2D untuk mendapatkan metrik font.
     * @return Koordinat X yang diperlukan agar teks berada di tengah.
     */
    private int getXforCenteredText(String text, Graphics2D g2) {
        int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth(); // Dapatkan lebar teks
        return screenWidth / 2 - length / 2; // Hitung posisi X untuk memusatkan teks
    }

    /**
     * Dipanggil saat tombol mouse diklik.
     * Metode ini meneruskan event klik mouse ke GamePresenter untuk penanganan logika.
     *
     * @param e Objek MouseEvent yang berisi informasi klik mouse.
     */
    @Override
    public void mouseClicked(MouseEvent e) {
        // Beri tahu Presenter bahwa ada klik mouse, Presenter yang akan memutuskan apa yang harus dilakukan
        if (gamePresenter != null) {
            gamePresenter.handleMouseClick(e.getX(), e.getY()); // Teruskan koordinat klik mouse
        }
    }

    // Implementasi kosong untuk metode MouseListener lainnya yang tidak digunakan
    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}

    // --- GETTERS UNTUK SKOR AKHIR (MUNGKIN AKAN DIHAPUS/DIREFRAKTOR) ---
    // Getter ini mungkin tidak lagi dibutuhkan di View karena data akan diakses melalui Presenter,
    // atau jika dibutuhkan, View seharusnya memintanya dari Presenter saat GameEnded dipanggil.
    /**
     * Mengambil skor akhir permainan.
     * @return Skor akhir.
     */
    public int getFinalScore() {
        if (gamePresenter != null) { // Tambahkan pengecekan null
            return gamePresenter.getScore(); // Ambil skor dari GamePresenter
        }
        return 0; // Atau lemparkan exception, tergantung pada perilaku yang diharapkan jika presenter null
    }

    /**
     * Mengambil jumlah bola akhir yang berhasil dimasukkan ke keranjang.
     * @return Jumlah bola yang masuk keranjang.
     */
    public int getFinalBallsInBasketCount() {
        if (gamePresenter != null) { // Tambahkan pengecekan null
            return gamePresenter.getBallsInBasketCount(); // Ambil jumlah bola dari GamePresenter
        }
        return 0;
    }

    /**
     * Mereset status game.
     * Metode ini mendelegasikan perintah reset ke GamePresenter.
     */
    public void resetGame() {
        // Panggil reset pada Presenter
        if (gamePresenter != null) {
            gamePresenter.resetGame(); // Minta GamePresenter untuk mereset game
        }
        this.requestFocusInWindow(); // Memastikan fokus kembali ke panel game
    }
}