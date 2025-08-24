/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package presenter;

import app.App; // Referensi ke controller utama aplikasi
import view.GameScreen; // Referensi ke tampilan utama game
import model.BasketModel; // Model data keranjang
import model.SkillBallModel; // Model data bola skill
import model.TileModel; // Model data ubin (tile) peta
import view.BasketView; // Implementasi tampilan keranjang
import view.SkillBallView; // Implementasi tampilan bola skill
import view.LassoView; // Implementasi tampilan lasso
import view.TileView; // Implementasi tampilan ubin

import java.util.ArrayList; // Untuk daftar dinamis
import java.util.List; // Antarmuka List
import java.util.Random; // Untuk angka acak

/**
 * GamePresenter bertanggung jawab mengelola logika permainan,
 * memperbarui status game, dan mengoordinasikan antara model dan view
 * untuk semua elemen dalam permainan.
 */
public class GamePresenter {
    private GameScoreManager scoreManager; // Mengelola skor dan penyimpanan
    private App appController; // Referensi ke kelas utama aplikasi
    private String currentUsername; // Nama pengguna yang sedang bermain

    private GameScreen gameScreen; // Referensi ke GameScreen (View utama game)

    // Presenter untuk setiap entitas dalam game
    private PlayerPresenter playerPresenter;
    private BasketPresenter basketPresenter;
    private LassoPresenter lassoPresenter;
    private TilePresenter tilePresenter;
    private List<SkillBallPresenter> skillBalls = new ArrayList<>(); // Daftar bola skill yang aktif

    private CollisionManager cChecker; // Objek untuk pengecekan tabrakan
    private InputManager keyH; // Penanganan input dari keyboard

    // Status permainan
    private int gameState;
    public final int playState = 1;      // Status bermain
    public final int gameOverState = 2; // Status permainan berakhir

    // Variabel waktu dan skor
    private final int GAME_DURATION_SECONDS = 60; // Durasi permainan dalam detik
    private int gameTimerCountdown; // Penghitung mundur waktu permainan
    private int score = 0; // Skor pemain saat ini
    private int ballsInBasketCount = 0; // Jumlah bola yang berhasil dimasukkan ke keranjang

    // Variabel untuk spawning bola
    private final int BALL_SPAWN_INTERVAL = 30; // Interval spawn bola (dalam frame)
    private int ballSpawnTimer = 0; // Penghitung waktu spawn bola
    private boolean spawnNextFromTopZone = true; // Menentukan zona spawn bola berikutnya
    private int lastUsedTopRow = -1;    // Baris terakhir yang digunakan untuk spawn di zona atas
    private int lastUsedBottomRow = -1; // Baris terakhir yang digunakan untuk spawn di zona bawah
    private Random rowRandomizer = new Random(); // Untuk memilih baris spawn acak

    /**
     * Konstruktor GamePresenter.
     * Menginisialisasi semua komponen game (model, view, presenter)
     * dan mengatur kondisi awal permainan.
     *
     * @param scoreManager Objek GameScoreManager.
     * @param appController Objek App (controller utama).
     * @param gameScreen Objek GameScreen (view game).
     * @param keyH Objek InputManager untuk input.
     */
    public GamePresenter(GameScoreManager scoreManager, App appController, GameScreen gameScreen, InputManager keyH) { 
        this.scoreManager = scoreManager;
        this.appController = appController;
        this.gameScreen = gameScreen;
        this.keyH = keyH;

        // Inisialisasi Tile System (Model dan Presenter)
        TileModel tileModel = new TileModel(gameScreen.maxScreenCol, gameScreen.maxScreenRow);
        TileView tileView = new TileView();
        this.tilePresenter = new TilePresenter(tileModel, tileView, gameScreen);
        this.tilePresenter.initializeTileSystem(); // Memuat data ubin dan peta

        // Inisialisasi CollisionManager dengan data yang diperlukan
        this.cChecker = new CollisionManager(gameScreen.tileSize, gameScreen.maxScreenCol, gameScreen.maxScreenRow, tileModel); 

        // Inisialisasi Player Presenter
        this.playerPresenter = new PlayerPresenter(gameScreen.tileSize, gameScreen.screenWidth, gameScreen.screenHeight, this.keyH, this.cChecker);

        // Inisialisasi Basket Presenter
        BasketModel basketModel = new BasketModel(gameScreen.screenWidth, gameScreen.screenHeight, gameScreen.tileSize);
        BasketView basketView = new BasketView();
        this.basketPresenter = new BasketPresenter(basketModel, basketView);

        // Inisialisasi Lasso Presenter
        LassoView lassoView = new LassoView();
        this.lassoPresenter = new LassoPresenter(gameScreen.tileSize, gameScreen.screenWidth, gameScreen.screenHeight, lassoView);

        // Mengatur penghitung waktu mundur game dan status game awal
        this.gameTimerCountdown = GAME_DURATION_SECONDS * gameScreen.FPS; // Konversi durasi ke frame
        this.gameState = playState; // Game dimulai dalam status bermain
    }

    /**
     * Mengatur nama pengguna saat ini untuk sesi permainan.
     * @param username Nama pengguna.
     */
    public void setCurrentUsername(String username) {
        this.currentUsername = username;
    }

    /**
     * Mengambil nama pengguna saat ini.
     * @return Nama pengguna.
     */
    public String getCurrentUsername() {
        return currentUsername;
    }

    /**
     * Memulai loop permainan.
     * Metode ini dipanggil untuk memulai atau melanjutkan permainan.
     * Mengatur status game ke `playState` dan mereset game.
     */
    public void startGameLoop() {
        this.gameState = playState;
        this.resetGame(); // Memastikan semua state game direset sebelum memulai
    }

    /**
     * Memperbarui status permainan setiap frame.
     * Ini adalah metode inti yang menggerakkan logika game.
     */
    public void updateGame() {
        if (gameState == playState) { // Hanya update jika game dalam status bermain
            // Cek apakah waktu permainan sudah habis
            if (gameTimerCountdown <= 0) {
                gameState = gameOverState; // Ubah status ke game over
                gameScreen.onGameEnded(); // Beri tahu GameScreen bahwa game berakhir
                return; // Hentikan update
            }
            gameTimerCountdown--; // Kurangi penghitung waktu

            // Cek jika tombol spasi ditekan (untuk mengakhiri game secara manual/debug)
            if (keyH != null && keyH.spacePressed) {
                gameState = gameOverState;
                gameScreen.onGameEnded();
                return;
            }

            // Perbarui status Player dan Lasso
            playerPresenter.update(lassoPresenter.isActive()); // Pemain bergerak jika lasso tidak aktif
            lassoPresenter.update(skillBalls); // Lasso berinteraksi dengan bola skill

            // Daftar untuk bola yang akan dihapus atau yang keluar layar
            List<SkillBallPresenter> ballsToRemove = new ArrayList<>();
            List<SkillBallPresenter> ballsThatWentOffScreen = new ArrayList<>();

            // Iterasi melalui semua bola skill aktif
            // Menggunakan salinan daftar untuk menghindari ConcurrentModificationException
            for (SkillBallPresenter ballPresenter : new ArrayList<>(skillBalls)) {
                ballPresenter.update(this.basketPresenter.getBasketBounds()); // Perbarui posisi dan status bola

                // Cek kolisi antara bola dan keranjang jika bola belum bergerak ke keranjang
                if (!ballPresenter.isMovingToBasket() && cChecker.checkBallBasketCollision(ballPresenter.getBounds(), this.basketPresenter.getBasketBounds())) {
                    ballPresenter.moveToBasket(); // Jika bertabrakan, buat bola bergerak ke keranjang
                }

                // Jika bola sudah di dalam keranjang, tambahkan ke daftar untuk dihapus
                if (ballPresenter.isInBasket()) {
                    ballsToRemove.add(ballPresenter);
                } 
                // Jika bola tidak aktif (keluar layar), tambahkan ke daftar untuk dihapus
                else if (!ballPresenter.isActive()) {
                    ballsThatWentOffScreen.add(ballPresenter);
                }
            }

            // Proses bola yang masuk keranjang: hapus dari daftar, tambahkan skor
            for (SkillBallPresenter ballPresenter : ballsToRemove) {
                skillBalls.remove(ballPresenter);
                if (ballPresenter != null) {
                    score += ballPresenter.getValue(); // Tambahkan nilai bola ke skor
                    ballsInBasketCount++;             // Hitung bola yang masuk keranjang
                }
            }

            // Proses bola yang keluar layar: hapus dari daftar
            for (SkillBallPresenter ballPresenter : ballsThatWentOffScreen) {
                skillBalls.remove(ballPresenter);
            }

            // Atur timer untuk spawn bola baru
            ballSpawnTimer++;
            if (ballSpawnTimer >= BALL_SPAWN_INTERVAL) {
                if (skillBalls.size() < 20) { // Batasi jumlah bola aktif di layar
                    spawnNewSkillBall(); // Spawn bola baru
                }
                ballSpawnTimer = 0; // Reset timer spawn
            }
        }
    }

    /**
     * Memunculkan bola skill baru di layar.
     * Mengatur posisi awal, arah, dan jenis bola secara acak.
     * Juga memastikan ada spasi yang cukup antar bola di baris yang sama.
     */
    private void spawnNewSkillBall() {
        // Buat model dan view baru untuk bola skill
        SkillBallModel newBallModel = new SkillBallModel(gameScreen.screenWidth, gameScreen.screenHeight, gameScreen.tileSize);
        SkillBallView newBallView = new SkillBallView();
        SkillBallPresenter newBallPresenter = new SkillBallPresenter(newBallModel, newBallView);

        int chosenRowNum; // Baris yang dipilih untuk spawn

        // Bergantian antara zona spawn atas dan bawah
        if (spawnNextFromTopZone) {
            newBallModel.setDirection("left"); // Bola dari zona atas bergerak ke kiri
            Integer[] rows = {1, 2}; // Baris yang mungkin di zona atas
            // Pilih baris acak, hindari baris terakhir yang digunakan
            chosenRowNum = selectRandomRowAvoidingLast(rows, lastUsedTopRow);
            if (chosenRowNum != -1) {
                lastUsedTopRow = chosenRowNum;
            } else { // Jika tidak ada pilihan lain, pilih acak dari semua baris
                chosenRowNum = rows[rowRandomizer.nextInt(rows.length)];
                lastUsedTopRow = chosenRowNum;
            }
            newBallModel.setX(gameScreen.screenWidth); // Mulai dari sisi kanan layar
        } else {
            newBallModel.setDirection("right"); // Bola dari zona bawah bergerak ke kanan
            Integer[] rows = {9, 10}; // Baris yang mungkin di zona bawah
            chosenRowNum = selectRandomRowAvoidingLast(rows, lastUsedBottomRow);
            if (chosenRowNum != -1) {
                lastUsedBottomRow = chosenRowNum;
            } else {
                chosenRowNum = rows[rowRandomizer.nextInt(rows.length)];
                lastUsedBottomRow = chosenRowNum;
            }
            newBallModel.setX(-newBallModel.getSize()); // Mulai dari sisi kiri layar (di luar)
        }
        // Atur posisi Y bola berdasarkan baris yang dipilih
        newBallModel.setY(chosenRowNum * gameScreen.tileSize);

        // Balikkan zona spawn untuk spawn berikutnya
        spawnNextFromTopZone = !spawnNextFromTopZone;

        // Pastikan ada spasi antar bola di baris yang sama
        SkillBallPresenter referenceBallPresenter = null;
        int minRequiredSpacing = SkillBallModel.FIXED_X_SPACING;

        for (SkillBallPresenter existingBallPresenter : skillBalls) {
            if (existingBallPresenter.getY() == newBallModel.getY() && existingBallPresenter.getDirection().equals(newBallModel.getDirection())) {
                if (newBallModel.getDirection().equals("left")) {
                    // Cari bola yang paling kanan di baris yang sama (untuk bola bergerak ke kiri)
                    if (referenceBallPresenter == null || existingBallPresenter.getX() > referenceBallPresenter.getX()) {
                        referenceBallPresenter = existingBallPresenter;
                    }
                } else {
                    // Cari bola yang paling kiri di baris yang sama (untuk bola bergerak ke kanan)
                    if (referenceBallPresenter == null || existingBallPresenter.getX() < referenceBallPresenter.getX()) {
                        referenceBallPresenter = existingBallPresenter;
                    }
                }
            }
        }

        // Sesuaikan posisi X bola baru untuk menghindari tumpang tindih
        if (newBallModel.getDirection().equals("left")) {
            if (referenceBallPresenter != null) {
                newBallModel.setX(Math.max(newBallModel.getX(), referenceBallPresenter.getX() + minRequiredSpacing));
            }
        } else {
            if (referenceBallPresenter != null) {
                newBallModel.setX(Math.min(newBallModel.getX(), referenceBallPresenter.getX() - minRequiredSpacing));
            }
        }
        skillBalls.add(newBallPresenter); // Tambahkan bola baru ke daftar aktif
    }

    /**
     * Memilih baris acak dari daftar `possibleRows`, menghindari baris terakhir yang digunakan (`lastRow`).
     * Jika tidak ada pilihan lain selain `lastRow`, `lastRow` mungkin akan dipilih.
     * @param possibleRows Array baris yang bisa dipilih.
     * @param lastRow Baris terakhir yang digunakan.
     * @return Nomor baris yang dipilih.
     */
    private int selectRandomRowAvoidingLast(Integer[] possibleRows, int lastRow) {
        List<Integer> availableChoices = new ArrayList<>();
        for (int row : possibleRows) {
            if (row != lastRow) {
                availableChoices.add(row);
            }
        }

        if (availableChoices.isEmpty()) {
            // Jika semua baris adalah lastRow (atau tidak ada baris), pilih secara acak dari semua baris
            if (possibleRows.length == 0) {
                return -1; // Atau lemparkan exception jika tidak ada baris sama sekali
            }
            return possibleRows[rowRandomizer.nextInt(possibleRows.length)];
        }

        return availableChoices.get(rowRandomizer.nextInt(availableChoices.size()));
    }

    /**
     * Menangani event klik mouse dari pengguna.
     * Jika game dalam status bermain, akan memicu lemparan lasso.
     * Jika game dalam status game over, akan memicu akhir game.
     * @param mouseX Koordinat X mouse.
     * @param mouseY Koordinat Y mouse.
     */
    public void handleMouseClick(int mouseX, int mouseY) {
        if (gameState == playState) {
            // Pastikan lasso dan pemain ada, dan waktu game masih berjalan
            if (lassoPresenter != null && playerPresenter != null && gameTimerCountdown > 0) {
                lassoPresenter.launchLasso(playerPresenter.getX(), playerPresenter.getY(), mouseX, mouseY);
            }
        } else if (gameState == gameOverState) {
            // Jika game sudah berakhir, panggil metode gameEnded untuk menyimpan skor dan kembali ke menu
            gameEnded(score, ballsInBasketCount); 
        }
    }

    /**
     * Dipanggil ketika permainan berakhir.
     * Menyimpan hasil permainan jika username ada, kemudian kembali ke menu utama.
     * @param sessionScore Skor yang dicapai dalam sesi ini.
     * @param sessionCount Jumlah bola yang dimasukkan dalam sesi ini.
     */
    public void gameEnded(int sessionScore, int sessionCount) {
        if (currentUsername != null && !currentUsername.isEmpty()) {
            scoreManager.saveGameResults(currentUsername, sessionScore, sessionCount); // Simpan hasil
        } 
        appController.showMenu(); // Kembali ke menu utama
    }

    /**
     * Mereset semua status game ke kondisi awal untuk memulai permainan baru.
     */
    public void resetGame() {
        score = 0; // Reset skor
        ballsInBasketCount = 0; // Reset jumlah bola masuk keranjang
        skillBalls.clear(); // Hapus semua bola skill aktif

        // Reset variabel spawn bola
        lastUsedTopRow = -1;
        lastUsedBottomRow = -1;
        spawnNextFromTopZone = true;

        ballSpawnTimer = 0; // Reset timer spawn bola
        gameTimerCountdown = GAME_DURATION_SECONDS * gameScreen.FPS; // Reset timer game

        // Reset state presenter terkait
        if (playerPresenter != null) {
            playerPresenter.resetPlayerState();
        }

        if (lassoPresenter != null) {
            lassoPresenter.resetLasso(); 
        }
        
        // Reset state key handler
        if (keyH != null) {
            keyH.resetKeys(); 
        }
        this.gameState = playState; // Set status game kembali ke bermain
    }

    // --- Metode Getters (Pengambil Nilai) ---
    public int getScore() {
        return score;
    }

    public int getBallsInBasketCount() {
        return ballsInBasketCount;
    }

    /**
     * Mengembalikan sisa waktu permainan dalam detik.
     * @return Sisa detik permainan.
     */
    public int getRemainingSeconds() {
        return (int) Math.ceil((double) gameTimerCountdown / gameScreen.FPS);
    }

    public int getGameState() {
        return gameState;
    }

    public PlayerPresenter getPlayerPresenter() {
        return playerPresenter;
    }

    public BasketPresenter getBasketPresenter() {
        return basketPresenter;
    }

    public LassoPresenter getLassoPresenter() {
        return lassoPresenter;
    }

    public TilePresenter getTilePresenter() {
        return tilePresenter;
    }

    public List<SkillBallPresenter> getSkillBalls() {
        return skillBalls;
    }

    public int getScreenWidth() {
        return gameScreen.screenWidth;
    }

    public int getScreenHeight() {
        return gameScreen.screenHeight;
    }
}