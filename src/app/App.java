/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package app;

import model.Database;
import presenter.GamePresenter;
import presenter.GameScoreManager;
import presenter.MenuPresenter;
import view.GameScreen;
import view.MainFrame;
import view.MenuScreen;
import view.CreditScreen; 
import presenter.InputManager;
import presenter.MusicManager;

import javax.swing.*;

public class App {

    private MainFrame mainFrame;
    private Database database;
    private GameScoreManager gameScoreManager;
    private MenuPresenter menuPresenter;
    private GamePresenter gamePresenter;

    private MenuScreen menuScreen;
    private GameScreen gameScreen;
    private CreditScreen creditScreen; // Layar kredit (BARU)

    private MusicManager MusicManager = new MusicManager();
    
    // Tambahkan variabel untuk melacak status musik
    private boolean isMenuMusicPlaying = false;
    private boolean isGameMusicPlaying = false;

    public App() {
        database = new Database();
        gameScoreManager = new GameScoreManager(database);

        mainFrame = new MainFrame();
        mainFrame.setCloseDatabaseOperation(() -> database.closeConnection());

        menuPresenter = new MenuPresenter(gameScoreManager, this);
        menuScreen = new MenuScreen(menuPresenter);
        menuPresenter.setView(menuScreen);

        gameScreen = new GameScreen(this::gameSessionEnded);

        InputManager gameInputManager = gameScreen.keyH;

        gamePresenter = new GamePresenter(
            gameScoreManager,
            this,
            gameScreen,
            gameInputManager
        );

        gameScreen.setGamePresenter(gamePresenter);

        // Inisialisasi CreditScreen dan tambahkan ke MainFrame
        creditScreen = new CreditScreen(this::showMenu);
        mainFrame.addScreen(creditScreen, MainFrame.CREDIT_SCREEN_KEY);

        mainFrame.addScreen(menuScreen, MainFrame.MENU_SCREEN_KEY);
        mainFrame.addScreen(gameScreen, MainFrame.GAME_SCREEN_KEY);

        showMenu();

        mainFrame.setVisible(true);
    }

    /**
     * Memulai permainan dengan username yang diberikan.
     * Menghentikan musik menu dan memutar musik game, mengatur ulang game,
     * menampilkan layar game, dan memulai thread game.
     * @param username Nama pengguna yang bermain
     */
    public void startGame(String username) {
        gamePresenter.setCurrentUsername(username);

        // Hentikan musik menu dan mulai musik game
        stopMenuMusic();
        startGameMusic();

        gamePresenter.resetGame();

        mainFrame.showScreen(MainFrame.GAME_SCREEN_KEY);

        gameScreen.startGameThread();
    }

    /**
     * Dipanggil saat sesi permainan berakhir.
     * Mengambil skor akhir dan jumlah bola dalam keranjang, memberi tahu presenter game,
     * dan menghentikan thread game jika masih berjalan.
     */
    public void gameSessionEnded() {
        if (gameScreen != null) {
            int finalScore = gameScreen.getFinalScore();
            int finalCount = gameScreen.getFinalBallsInBasketCount();

            gamePresenter.gameEnded(finalScore, finalCount);

            if (gameScreen.gameThread != null && gameScreen.gameThread.isAlive()) {
                gameScreen.gameThread.interrupt();
                gameScreen.gameThread = null;
            }
        }
    }

    /**
     * Menampilkan layar menu utama.
     * Menghentikan musik game (jika ada) dan memulai musik menu (jika belum diputar),
     * lalu me-refresh menu dan menampilkannya di frame utama.
     */
    public void showMenu() {
        // Hentikan musik game jika sedang diputar
        if (isGameMusicPlaying) {
            stopGameMusic();
        }
        
        // Mulai musik menu hanya jika belum diputar
        if (!isMenuMusicPlaying) {
            startMenuMusic();
        }

        menuPresenter.refreshMenu();

        mainFrame.showScreen(MainFrame.MENU_SCREEN_KEY);
    }

    /**
     * Menampilkan layar kredit.
     * Musik menu akan tetap diputar saat layar kredit ditampilkan.
     */
    public void showCredits() {
        // Musik menu tetap berjalan, tidak ada perubahan musik
        mainFrame.showScreen(MainFrame.CREDIT_SCREEN_KEY);
    }

    /**
     * Memulai musik menu dan menandai statusnya
     */
    private void startMenuMusic() {
        MusicManager.playLoop("assets/music/menu_music.wav");
        isMenuMusicPlaying = true;
        isGameMusicPlaying = false;
    }

    /**
     * Menghentikan musik menu dan menandai statusnya
     */
    private void stopMenuMusic() {
        if (isMenuMusicPlaying) {
            MusicManager.stop();
            isMenuMusicPlaying = false;
        }
    }

    /**
     * Memulai musik game dan menandai statusnya
     */
    private void startGameMusic() {
        MusicManager.playLoop("assets/music/game_music.wav");
        isGameMusicPlaying = true;
        isMenuMusicPlaying = false;
    }

    /**
     * Menghentikan musik game dan menandai statusnya
     */
    private void stopGameMusic() {
        if (isGameMusicPlaying) {
            MusicManager.stop();
            isGameMusicPlaying = false;
        }
    }

    /**
     * Mengakhiri aplikasi.
     * Jika game sedang berjalan, panggil gameSessionEnded().
     * Menghentikan musik, menutup koneksi database, dan keluar dari sistem.
     */
    public void quitGame() {
        if (gamePresenter != null && gamePresenter.getGameState() == gamePresenter.playState) {
             gameSessionEnded();
        }

        MusicManager.stop();
        isMenuMusicPlaying = false;
        isGameMusicPlaying = false;

        database.closeConnection();

        System.exit(0);
    }

    /**
     * Metode utama untuk menjalankan aplikasi.
     * Memulai aplikasi di Event Dispatch Thread (EDT) Swing.
     * @param args Argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(App::new);
    }
}