/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package presenter; 

import javax.sound.sampled.*; // Mengimpor semua kelas yang diperlukan untuk pemutaran audio
import java.io.IOException;  // Untuk menangani kesalahan input/output
import java.net.URL;     // Untuk menemukan lokasi resource (file audio)

/**
 * MusicManager bertanggung jawab untuk mengelola dan memutar file audio,
 * khususnya untuk musik latar dalam aplikasi atau game.
 * Kelas ini bertindak sebagai presenter yang mengurus logika pemutaran audio.
 */
public class MusicManager {
    private Clip clip; // Objek Clip digunakan untuk memutar file audio dalam memori

    /**
     * Memulai pemutaran file audio secara berulang (loop terus-menerus).
     * Jika ada musik yang sedang diputar, musik tersebut akan dihentikan dan ditutup terlebih dahulu.
     *
     * @param filePath Lokasi file audio yang akan diputar, relatif terhadap classpath.
     * Contoh: "audio/background_music.wav"
     */
    public void playLoop(String filePath) {
        try {
            // Jika ada clip yang sedang berjalan, hentikan dan tutup dulu.
            // Ini mencegah beberapa musik bermain bersamaan jika playLoop dipanggil lagi.
            if (clip != null && clip.isRunning()) {
                clip.stop();
                clip.close();
            }

            // Mencari lokasi file audio menggunakan ClassLoader agar dapat diakses
            // dengan benar dari dalam JAR atau struktur proyek.
            URL soundURL = getClass().getClassLoader().getResource(filePath);
            if (soundURL == null) {
                System.err.println("File audio tidak ditemukan: " + filePath);
                return; // Keluar dari metode jika file tidak ditemukan
            }

            // Mendapatkan AudioInputStream dari URL file audio
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundURL);

            // Mendapatkan objek Clip yang bisa digunakan untuk memutar audio
            clip = AudioSystem.getClip();

            // Membuka clip dengan AudioInputStream
            clip.open(audioStream);

            // Memulai pemutaran secara berulang terus-menerus
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (UnsupportedAudioFileException e) {
            System.err.println("Format file audio tidak didukung: " + filePath);
            e.printStackTrace();
        } catch (IOException e) {
            System.err.println("Kesalahan I/O saat membaca file audio: " + filePath);
            e.printStackTrace();
        } catch (LineUnavailableException e) {
            System.err.println("Line audio tidak tersedia.");
            e.printStackTrace();
        }
    }

    /**
     * Menghentikan pemutaran audio saat ini jika sedang berjalan.
     */
    public void stop() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
        }
    }

    /**
     * Menutup clip dan membuang sumber daya sistem yang terkait dengannya.
     * Penting untuk memanggil metode ini saat musik tidak lagi dibutuhkan
     * untuk menghindari kebocoran memori atau sumber daya.
     */
    public void close() {
        if (clip != null) {
            clip.close();
        }
    }

    /**
     * Mengembalikan objek Clip saat ini.
     * Metode ini dapat digunakan untuk memeriksa status pemutaran musik
     * atau untuk mengontrol volume atau posisi pemutaran secara lebih lanjut
     * jika diperlukan oleh logika game.
     *
     * @return Objek Clip yang sedang digunakan, atau null jika tidak ada clip yang aktif.
     */
    public Clip getClip() {
        return clip;
    }
}