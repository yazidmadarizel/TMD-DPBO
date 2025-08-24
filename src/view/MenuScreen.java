/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package view;

import presenter.MenuPresenter;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter; 
import java.awt.event.MouseEvent; 
import java.util.List;

// Kelas MenuScreen merepresentasikan tampilan (view) untuk layar menu utama permainan.
// View tidak perlu tahu tentang detail Model (MenuEntry), hanya berinteraksi dengan Presenter.
public class MenuScreen extends JPanel {
    private MenuPresenter presenter;
    private JTextField usernameField;
    private JButton playButton;
    private JButton quitButton;
    private JButton creditsButton;
    private JTable scoreboardTable;
    private DefaultTableModel tableModel;
    private JLabel statusLabel;

    // Font kustom untuk nuansa piksel-art
    private static Font pixelFont = new Font("Monospaced", Font.BOLD, 14);

    // Konstruktor untuk MenuScreen.
    public MenuScreen(MenuPresenter presenter) {
        this.presenter = presenter;
        setName(MainFrame.MENU_SCREEN_KEY);
        initUI();
    }

    // Menginisialisasi dan menata letak semua komponen UI pada MenuScreen.
    private void initUI() {
        // Mengatur warna latar belakang gelap
        setBackground(new Color(40, 44, 52));

        setLayout(null);
        setPreferredSize(new Dimension(500, 450));

        // Label Judul
        JLabel titleLabel = new JLabel("COLLECT THE SKILL BALLS", SwingConstants.CENTER);
        titleLabel.setFont(pixelFont.deriveFont(Font.BOLD, 24));
        titleLabel.setForeground(new Color(255, 255, 0));
        titleLabel.setBounds(0, 30, 500, 30);
        add(titleLabel);

        // Label Username
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(pixelFont);
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setBounds(50, 100, 100, 25);
        add(usernameLabel);

        // Field Username
        usernameField = new JTextField();
        usernameField.setFont(pixelFont);
        usernameField.setBackground(new Color(60, 65, 75));
        usernameField.setForeground(Color.WHITE);
        usernameField.setCaretColor(Color.WHITE);
        usernameField.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255), 1));
        usernameField.setBounds(160, 100, 180, 25);
        add(usernameField);

        // Tombol Play
        playButton = new JButton("Play");
        playButton.setFont(pixelFont.deriveFont(Font.BOLD, 16));
        playButton.setBackground(new Color(0, 150, 0));
        playButton.setForeground(Color.WHITE);
        playButton.setFocusPainted(false);
        playButton.setBorder(BorderFactory.createRaisedBevelBorder());
        playButton.setBounds(360, 100, 90, 25);
        add(playButton);

        // Tabel Scoreboard
        String[] columnNames = {"Username", "Score", "Count"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Sel tidak bisa diedit
            }
        };
        scoreboardTable = new JTable(tableModel);
        scoreboardTable.setFont(pixelFont.deriveFont(Font.PLAIN, 12));
        scoreboardTable.setBackground(new Color(70, 75, 85));
        scoreboardTable.setForeground(Color.WHITE);
        scoreboardTable.setGridColor(new Color(90, 95, 105));
        scoreboardTable.getTableHeader().setFont(pixelFont.deriveFont(Font.BOLD, 12));
        scoreboardTable.getTableHeader().setBackground(new Color(50, 55, 65));
        scoreboardTable.getTableHeader().setForeground(new Color(0, 255, 255));
        scoreboardTable.setRowHeight(20);
        scoreboardTable.setSelectionBackground(new Color(100, 105, 115));
        scoreboardTable.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(scoreboardTable);
        scrollPane.setBounds(50, 160, 400, 180);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255), 1));
        add(scrollPane);

        // Tombol Quit
        quitButton = new JButton("Quit");
        quitButton.setFont(pixelFont.deriveFont(Font.BOLD, 16));
        quitButton.setBackground(new Color(150, 0, 0));
        quitButton.setForeground(Color.WHITE);
        quitButton.setFocusPainted(false);
        quitButton.setBorder(BorderFactory.createRaisedBevelBorder());
        quitButton.setBounds(50, 370, 100, 30);
        add(quitButton);

        // Tombol Credits (Baru)
        creditsButton = new JButton("Credits");
        creditsButton.setFont(pixelFont.deriveFont(Font.BOLD, 16));
        creditsButton.setBackground(new Color(100, 100, 0)); // Warna emas/kuning
        creditsButton.setForeground(Color.WHITE);
        creditsButton.setFocusPainted(false);
        creditsButton.setBorder(BorderFactory.createRaisedBevelBorder());
        creditsButton.setBounds(350, 370, 100, 30);
        add(creditsButton);

        // Label Status
        statusLabel = new JLabel("Enter username and click Play.", SwingConstants.CENTER);
        statusLabel.setFont(pixelFont.deriveFont(Font.PLAIN, 12));
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setBounds(50, 410, 400, 25);
        add(statusLabel);

        // Penanganan Event (Action Listeners)
        playButton.addActionListener(e -> {
            String username = usernameField.getText().trim();
            if (username.isEmpty()) {
                setStatus("Username tidak boleh kosong.", true);
                return;
            }
            presenter.onPlayClicked(username); // Memberi tahu Presenter bahwa tombol Play diklik
        });

        quitButton.addActionListener(e -> presenter.onQuitClicked()); // Memberi tahu Presenter bahwa tombol Quit diklik
        creditsButton.addActionListener(e -> presenter.onCreditsClicked()); // Memberi tahu Presenter bahwa tombol Credits diklik

        // Menambahkan MouseListener ke scoreboardTable
        scoreboardTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = scoreboardTable.getSelectedRow();
                if (selectedRow != -1) { // Pastikan ada baris yang dipilih
                    // Ambil username dari kolom pertama (indeks 0)
                    String username = (String) scoreboardTable.getValueAt(selectedRow, 0);
                    usernameField.setText(username); // Set username ke JTextField
                }
            }
        });
    }

    /**
     * Memperbarui tabel scoreboard dengan daftar data baris yang diberikan.
     * View tidak perlu tahu tipe objek asli (MenuEntry), hanya menerima Object[]
     * yang sudah disiapkan oleh Presenter.
     *
     * @param rowData Daftar array objek, di mana setiap array merepresentasikan satu baris data (username, skor, count).
     */
    public void displayScores(List<Object[]> rowData) {
        tableModel.setRowCount(0); // Menghapus semua baris yang ada
        if (rowData != null) {
            for (Object[] row : rowData) {
                tableModel.addRow(row); // Menambahkan baris baru
            }
        }
    }

    /**
     * Mengatur teks dan warna label status.
     *
     * @param message Pesan status yang akan ditampilkan.
     * @param isError True jika pesan adalah error (akan berwarna merah), false jika normal (akan berwarna hijau).
     */
    public void setStatus(String message, boolean isError) {
        statusLabel.setText(message);
        // Menggunakan warna yang lebih cerah agar pesan status menonjol
        statusLabel.setForeground(isError ? new Color(255, 50, 50) : new Color(0, 255, 0));
    }

    /**
     * Mengembalikan teks yang saat ini ada di bidang username.
     *
     * @return Teks username.
     */
    public String getUsername() {
        return usernameField.getText().trim();
    }
}