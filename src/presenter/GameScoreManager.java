/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package presenter;

import java.sql.ResultSet; // Digunakan untuk menyimpan hasil dari query SELECT
import java.sql.SQLException; // Digunakan untuk menangani pengecualian SQL
import java.util.ArrayList; // Digunakan untuk membuat daftar dinamis
import java.util.List; // Antarmuka untuk koleksi daftar

import model.Database;
import model.MenuEntry;

public class GameScoreManager {
    private Database db; // Objek Database untuk berinteraksi dengan database

    // Konstruktor untuk kelas GameScoreManager.
   
    public GameScoreManager(Database database) {
        this.db = database;
    }

    // Memastikan bahwa seorang pengguna (user) ada di dalam database.
    
    public void ensureOrRegisterUser(String username) {
        // Query SQL untuk memeriksa apakah pengguna sudah ada berdasarkan username
        String checkUserSQL = "SELECT id FROM thasil WHERE username = '" + username + "'";
        try (ResultSet rs = db.selectQuery(checkUserSQL)) {
            // Jika rs.next() mengembalikan false, berarti tidak ada baris yang ditemukan,
            // yang artinya pengguna belum ada.
            if (!rs.next()) {
                // Query SQL untuk menyisipkan pengguna baru dengan skor dan jumlah awal 0
                String insertUserSQL = "INSERT INTO thasil (username, skor, count) VALUES ('" + username + "', 0, 0)";
                db.insertUpdateDeleteQuery(insertUserSQL); // Eksekusi query INSERT
            }
        } catch (SQLException e) {
            // Menangani kesalahan SQL yang mungkin terjadi selama pemeriksaan atau pendaftaran
            System.err.println("Kesalahan saat memeriksa atau mendaftarkan pengguna '" + username + "': " + e.getMessage());
       
        }
    }

    // Menyimpan hasil sesi permainan, menambahkan skor dan jumlah item yang dikumpulkan
    
    public void saveGameResults(String username, int sessionScore, int sessionCount) {
        // Query SQL untuk mengambil skor dan jumlah saat ini dari pengguna
        String selectSQL = "SELECT skor, count FROM thasil WHERE username = '" + username + "'";
        try (ResultSet rs = db.selectQuery(selectSQL)) {
            // Jika pengguna ditemukan dalam database
            if (rs.next()) {
                int currentTotalScore = rs.getInt("skor");   // Ambil total skor saat ini
                int currentTotalCount = rs.getInt("count"); // Ambil total jumlah item saat ini

                // Hitung total skor dan jumlah item yang baru
                int newTotalScore = currentTotalScore + sessionScore;
                int newTotalCount = currentTotalCount + sessionCount;

                // Query SQL untuk memperbarui total skor dan jumlah item pengguna
                String updateSQL = "UPDATE thasil SET skor = " + newTotalScore + ", count = " + newTotalCount +
                                   " WHERE username = '" + username + "'";
                db.insertUpdateDeleteQuery(updateSQL); // Eksekusi query UPDATE

            } else {
                // Kasus ini seharusnya sudah ditangani oleh ensureOrRegisterUser,
                // namun sebagai cadangan, kita bisa menyisipkan pengguna jika entah bagaimana tidak terdaftar.
                System.err.println("Pengguna '" + username + "' tidak ditemukan saat menyimpan hasil. Mencoba menyisipkan.");
                String insertUserSQL = "INSERT INTO thasil (username, skor, count) VALUES ('" + username + "', " + sessionScore + ", " + sessionCount + ")";
                db.insertUpdateDeleteQuery(insertUserSQL); // Eksekusi query INSERT sebagai fallback
            }
        } catch (SQLException e) {
            // Menangani kesalahan SQL yang mungkin terjadi saat menyimpan hasil permainan
            System.err.println("Kesalahan saat menyimpan hasil permainan untuk pengguna '" + username + "': " + e.getMessage());
        }
    }

    // Mengambil semua entri papan skor dari database, diurutkan berdasarkan skor secara menurun (tertinggi di atas).
    
    public List<MenuEntry> getMenuData() {
        List<MenuEntry> entries = new ArrayList<>(); // Buat daftar kosong untuk menyimpan entri
        // Query SQL untuk memilih username, skor, dan jumlah dari tabel 'thasil',
        // diurutkan berdasarkan skor secara menurun.
        String sql = "SELECT username, skor, count FROM thasil ORDER BY skor DESC";
        try (ResultSet rs = db.selectQuery(sql)) {
            // Iterasi melalui setiap baris hasil dari query
            while (rs.next()) {
                // Tambahkan objek MenuEntry baru ke daftar dengan data yang diambil dari ResultSet
                entries.add(new MenuEntry(
                                rs.getString("username"), // Ambil username
                                rs.getInt("skor"),       // Ambil skor
                                rs.getInt("count")       // Ambil jumlah
                ));
            }
        } catch (SQLException e) {
            // Menangani kesalahan SQL yang mungkin terjadi saat memuat data menu (papan skor)
            System.err.println("Kesalahan saat memuat data menu: " + e.getMessage());
        }
        return entries; // Kembalikan daftar entri papan skor
    }
}