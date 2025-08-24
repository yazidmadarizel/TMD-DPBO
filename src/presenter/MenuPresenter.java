/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package presenter;

import view.MenuScreen;          // Mengimpor kelas MenuScreen (View)
import app.App;                  // Mengimpor kelas App (Controller utama)
import model.MenuEntry;          // Mengimpor Model MenuEntry (hanya di Presenter, tidak di View)

import java.util.List;
import java.util.stream.Collectors; // Digunakan untuk transformasi data

// Kelas MenuPresenter bertindak sebagai perantara antara MenuScreen (View) dan Model.
// Ini bertanggung jawab untuk logika bisnis dan pembaruan View.
public class MenuPresenter {
    private MenuScreen view;              // Referensi ke View
    private GameScoreManager model;       // Referensi ke Model
    private App appController;            // Referensi ke Controller utama aplikasi

    // Konstruktor untuk kelas MenuPresenter.
    public MenuPresenter(GameScoreManager model, App appController) {
        this.model = model;
        this.appController = appController;
    }

    /**
     * Mengatur View (MenuScreen) yang terkait dengan Presenter ini.
     * Setelah View diatur, data awal akan dimuat.
     *
     * @param view Objek MenuScreen yang akan dikelola oleh Presenter ini.
     */
    public void setView(MenuScreen view) {
        this.view = view;
        loadInitialData(); // Muat data awal (misalnya daftar skor) segera setelah view diatur
    }

    /**
     * Memuat data awal (daftar skor) dari Model dan menampilkannya di View.
     * Presenter yang bertanggung jawab untuk mengubah data Model (MenuEntry)
     * menjadi format yang bisa ditampilkan oleh View (Object[]).
     */
    public void loadInitialData() {
        if (view != null) {
            List<MenuEntry> entries = model.getMenuData(); // Dapatkan data MenuEntry dari Model

            // Ubah List<MenuEntry> menjadi List<Object[]> yang berisi data untuk tabel View.
            // View tidak perlu tahu apa itu MenuEntry, ia hanya menerima data generik.
            List<Object[]> rowData = entries.stream()
                                            .map(entry -> new Object[]{entry.getUsername(), entry.getSkor(), entry.getCount()})
                                            .collect(Collectors.toList());

            view.displayScores(rowData); // Kirim data yang sudah diubah ke View
        }
    }

    /**
     * Dipanggil ketika tombol "Play" di View diklik.
     * Mengelola validasi username dan memulai permainan.
     *
     * @param username Username yang dimasukkan oleh pengguna.
     */
    public void onPlayClicked(String username) {
        // Validasi username: tidak boleh null atau kosong setelah di-trim
        if (username == null || username.trim().isEmpty()) {
            view.setStatus("Username tidak boleh kosong.", true); // Tampilkan pesan error di View
            return; // Hentikan proses jika username tidak valid
        }
        // Pastikan pengguna ada di database; jika tidak, daftarkan dengan skor 0
        model.ensureOrRegisterUser(username);
        view.setStatus("Memulai permainan untuk " + username + "...", false); // Tampilkan status di View
        // Memberi tahu App Controller untuk beralih ke layar permainan dengan username yang diberikan
        appController.startGame(username);
    }

    /**
     * Dipanggil ketika tombol "Quit" di View diklik.
     * Meminta App Controller untuk keluar dari game.
     */
    public void onQuitClicked() {
        appController.quitGame(); // Meminta App Controller untuk keluar dari game
    }

    /**
     * Dipanggil ketika tombol "Credits" di View diklik.
     * Meminta App Controller untuk menampilkan layar kredit.
     */
    public void onCreditsClicked() {
        appController.showCredits(); // Meminta App Controller untuk menampilkan layar kredit
    }

    /**
     * Memaksa refresh data menu.
     * Berguna jika data skor berubah di tempat lain dan menu perlu diperbarui.
     */
    public void refreshMenu() {
        loadInitialData(); // Panggil ulang loadInitialData untuk memuat data terbaru
    }
}