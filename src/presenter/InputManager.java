/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package presenter; // Mengubah paket menjadi 'presenter'

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener; 

/**
 * InputManager bertanggung jawab untuk menangani masukan dari keyboard,
 * bertindak sebagai presenter yang menerjemahkan event keyboard mentah
 * menjadi status yang mudah digunakan oleh logika game.
 * Kelas ini melacak status penekanan tombol arah dan spasi.
 */
public class InputManager implements KeyListener {

    // Variabel boolean publik yang menunjukkan status penekanan tombol.
    // Ini sering diakses oleh komponen game (seperti karakter pemain)
    // untuk menentukan pergerakan atau aksi.
    public boolean upPressed, downPressed, leftPressed, rightPressed;
    public boolean spacePressed; 

    /**
     * Metode ini dipanggil ketika sebuah tombol diketik (ditekan lalu dilepas).
     * Umumnya tidak ideal untuk pergerakan terus-menerus karena hanya terpicu sekali
     * per siklus tekan/lepas tombol. Kita membiarkannya kosong karena penekanan tombol
     * ditangani oleh keyPressed dan keyReleased untuk input yang lebih mulus.
     * @param e KeyEvent yang dihasilkan dari pengetikan tombol.
     */
    @Override
    public void keyTyped(KeyEvent e) {
        // Tidak ada implementasi yang diperlukan untuk penanganan input spesifik ini
    }

    /**
     * Metode ini dipanggil ketika sebuah tombol ditekan.
     * Ini mengatur flag boolean yang sesuai menjadi true, menandakan tombol sedang ditahan.
     * @param e KeyEvent yang dihasilkan dari penekanan tombol.
     */
    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode(); // Mendapatkan kode integer dari tombol yang ditekan

        // Periksa tombol 'W' atau Panah Atas untuk pergerakan ke atas
        if (code == KeyEvent.VK_W || code == KeyEvent.VK_UP) {
            upPressed = true;
        }
        // Periksa tombol 'S' atau Panah Bawah untuk pergerakan ke bawah
        if (code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) {
            downPressed = true;
        }
        // Periksa tombol 'A' atau Panah Kiri untuk pergerakan ke kiri
        if (code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT) {
            leftPressed = true;
        }
        // Periksa tombol 'D' atau Panah Kanan untuk pergerakan ke kanan
        if (code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        }
        // Periksa tombol Spasi
        if (code == KeyEvent.VK_SPACE) {
            spacePressed = true;
        }
    }

    /**
     * Metode ini dipanggil ketika sebuah tombol dilepas.
     * Ini mengatur flag boolean yang sesuai menjadi false, menandakan tombol tidak lagi ditahan.
     * @param e KeyEvent yang dihasilkan dari pelepasan tombol.
     */
    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode(); // Mendapatkan kode integer dari tombol yang dilepas

        // Atur 'upPressed' menjadi false saat tombol 'W' atau Panah Atas dilepas
        if (code == KeyEvent.VK_W || code == KeyEvent.VK_UP) {
            upPressed = false;
        }
        // Atur 'downPressed' menjadi false saat tombol 'S' atau Panah Bawah dilepas
        if (code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) {
            downPressed = false;
        }
        // Atur 'leftPressed' menjadi false saat tombol 'A' atau Panah Kiri dilepas
        if (code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT) {
            leftPressed = false;
        }
        // Atur 'rightPressed' menjadi false saat tombol 'D' atau Panah Kanan dilepas
        if (code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) {
            rightPressed = false;
        }
        // Atur 'spacePressed' menjadi false saat tombol Spasi dilepas
        if (code == KeyEvent.VK_SPACE) {
            spacePressed = false;
        }
    }

    /**
     * Mengatur ulang semua status tombol yang ditekan menjadi 'false'.
     * Ini berguna untuk skenario seperti memulai ulang game, mengganti layar,
     * atau ketika input perlu dibersihkan untuk mencegah perilaku tombol yang "macet".
     */
    public void resetKeys() {
        upPressed = false;
        downPressed = false;
        leftPressed = false;
        rightPressed = false;
        spacePressed = false;
    }
}