/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.HashMap;
import java.util.Map;

// MainFrame adalah jendela utama aplikasi yang mengelola perpindahan antar layar.
public class MainFrame extends JFrame {
    private CardLayout cardLayout; // Layout manager yang memungkinkan peralihan antar panel
    private JPanel mainPanel; // Panel utama yang akan menampung semua "layar" game
    private Map<String, JPanel> screens; // Menyimpan referensi ke setiap layar dengan kunci unik

    // Konstanta kunci untuk mengidentifikasi setiap layar/panel
    public static final String MENU_SCREEN_KEY = "MENU"; // Kunci untuk layar menu utama
    public static final String GAME_SCREEN_KEY = "GAME"; // Kunci untuk layar permainan
    public static final String CREDIT_SCREEN_KEY = "CREDIT"; // Kunci untuk layar kredit atau informasi (BARU)

    private Runnable closeDatabaseOperation; // Operasi yang akan dijalankan saat aplikasi ditutup (misalnya, menutup koneksi DB)

    // Konstruktor untuk MainFrame.
    public MainFrame() {
        setTitle("Collect the Skill Balls"); // Mengatur judul jendela frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Mengatur operasi default saat tombol close ditekan (keluar dari aplikasi)
        setResizable(false); // Mencegah pengguna mengubah ukuran jendela frame

        cardLayout = new CardLayout(); // Membuat instance CardLayout baru
        mainPanel = new JPanel(cardLayout); // Membuat JPanel baru dan mengaturnya menggunakan CardLayout
        screens = new HashMap<>(); // Inisialisasi map untuk menyimpan layar

        add(mainPanel); // Menambahkan mainPanel ke dalam JFrame
        // `pack()` dan `setLocationRelativeTo(null)` akan dipanggil setelah layar pertama ditambahkan
    }

    // Menambahkan layar (JPanel) baru ke mainPanel dengan kunci identifikasi tertentu.
    public void addScreen(JPanel screen, String key) {
        screens.put(key, screen); // Menyimpan referensi layar di map
        mainPanel.add(screen, key); // Menambahkan panel layar ke mainPanel dengan kunci yang diberikan

        // Atur ukuran frame berdasarkan ukuran preferensi layar pertama yang ditambahkan
        if (mainPanel.getComponentCount() == 1) {
            setPreferredSize(screen.getPreferredSize());
            pack(); // Mengatur ukuran frame agar sesuai dengan konten yang disukai (preferred size)
            setLocationRelativeTo(null); // Menempatkan frame di tengah layar
        }
    }

    // Menampilkan layar yang diidentifikasi oleh kunci yang diberikan.
    public void showScreen(String key) {
        cardLayout.show(mainPanel, key); // Menampilkan panel yang sesuai dengan kunci di mainPanel

        // Dapatkan referensi ke komponen (layar) yang baru saja ditampilkan
        Component currentCard = screens.get(key);

        if (currentCard != null) {
            // Perbarui ukuran frame agar sesuai dengan preferred size dari layar yang baru ditampilkan
            setPreferredSize(currentCard.getPreferredSize());
            pack(); // Mengatur ulang ukuran frame
            setLocationRelativeTo(null); // Memusatkan ulang frame setelah mengatur ukuran
            currentCard.requestFocusInWindow(); // Penting untuk KeyListener di GameScreen (memastikan layar yang ditampilkan menerima input keyboard)
        }
    }

    // Menambahkan operasi penanganan penutupan jendela.
    public void setCloseDatabaseOperation(Runnable onClose) {
        this.closeDatabaseOperation = onClose; // Simpan Runnable untuk dieksekusi saat penutupan
        // Menambahkan WindowListener untuk mendengarkan event penutupan jendela
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent windowEvent) {
                // Jika onClose Runnable tidak null, jalankan operasinya
                if (closeDatabaseOperation != null) {
                    closeDatabaseOperation.run(); // Menjalankan Runnable yang diberikan (misalnya, menutup koneksi DB)
                }
            }
        });
    }
}