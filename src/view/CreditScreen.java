/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */


package view;

import javax.swing.*;
import java.awt.*;

// Kelas CreditScreen menampilkan semua informasi kredit aset.
public class CreditScreen extends JPanel {

    public static final String CREDIT_SCREEN_KEY = "CreditScreen"; // Kunci unik untuk layar ini

    private JButton backButton; // Tombol untuk kembali ke menu

    // Custom font untuk nuansa pixel-art
    private static Font pixelFont = new Font("Monospaced", Font.BOLD, 14);

    // Konstruktor untuk CreditScreen
    public CreditScreen(Runnable onBackToMenu) {
        setName(CREDIT_SCREEN_KEY); // Mengatur nama layar
        initUI(onBackToMenu);
    }

    // Menginisialisasi dan menata letak semua komponen UI pada CreditScreen.
    private void initUI(Runnable onBackToMenu) {
        setBackground(new Color(40, 44, 52)); // Warna latar belakang yang sama dengan menu
        setLayout(null); // Menggunakan layout null untuk penempatan manual
        setPreferredSize(new Dimension(500, 600)); // Ukuran layar

        // Label Judul Kredit
        JLabel titleLabel = new JLabel("CREDITS", SwingConstants.CENTER);
        titleLabel.setFont(pixelFont.deriveFont(Font.BOLD, 28)); // Font lebih besar
        titleLabel.setForeground(new Color(255, 255, 0)); // Warna kuning
        titleLabel.setBounds(0, 30, 500, 40);
        add(titleLabel);

        // Area Teks untuk Daftar Kredit
        JTextArea creditsTextArea = new JTextArea(
            "Game Music: https://pixabay.com/music/alternative-dawnforest-chill-215553\n" +
            "Menu Music: https://pixabay.com/music/solo-instruments-magic-forest-318165\n" +
            "Basket Asset: https://opengameart.org/content/dungeon-tileset\n" +
            "Skillball Asset: https://www.pixilart.com/art/a-ball-of-energy-afb035cc27792af\n" +
            "Player Asset: https://penzilla.itch.io/hooded-protagonist\n" +
            "Tile Asset: https://craftpix.net/freebies/free-2d-top-down-pixel-dungeon-asset-pack/"
        );
        creditsTextArea.setFont(pixelFont.deriveFont(Font.PLAIN, 12)); // Font lebih kecil
        creditsTextArea.setBackground(new Color(40, 44, 52)); // Latar belakang transparan
        creditsTextArea.setForeground(new Color(200, 200, 200)); // Warna teks abu-abu terang
        creditsTextArea.setEditable(false); // Tidak bisa diedit
        creditsTextArea.setLineWrap(true); // Membungkus teks jika terlalu panjang
        creditsTextArea.setWrapStyleWord(true); // Membungkus berdasarkan kata
        creditsTextArea.setBounds(50, 100, 400, 300); // Posisi dan ukuran
        add(creditsTextArea);

        // Tombol Kembali
        backButton = new JButton("Back to Menu");
        backButton.setFont(pixelFont.deriveFont(Font.BOLD, 16));
        backButton.setBackground(new Color(50, 100, 150)); // Warna biru
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBorder(BorderFactory.createRaisedBevelBorder());
        backButton.setBounds(150, 450, 200, 40);
        backButton.addActionListener(e -> onBackToMenu.run()); // Menjalankan callback saat diklik
        add(backButton);
    }
}