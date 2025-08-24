/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package presenter;

import java.awt.Rectangle;   // Diperlukan untuk objek area tabrakan (solid area)
import java.awt.Graphics2D;  // Diperlukan untuk menggambar grafis
import java.util.List;       // Untuk daftar bola skill

import view.LassoView;       // Mengimpor tampilan (view) untuk lasso
import model.LassoModel;     // Mengimpor model data untuk lasso

/**
 * LassoPresenter bertindak sebagai perantara antara LassoModel (data)
 * dan LassoView (tampilan). Ia mengelola logika lemparan, penarikan,
 * deteksi tabrakan dengan bola skill, serta status cooldown lasso.
 */
public class LassoPresenter {
    private LassoModel model; // Referensi ke model data lasso
    private LassoView view;   // Referensi ke tampilan lasso
    
    private int tileSize; // Ukuran satu ubin/tile, mungkin digunakan untuk perhitungan posisi relatif

    private SkillBallPresenter caughtBall; // Bola skill yang berhasil ditangkap oleh lasso

    /**
     * Konstruktor untuk LassoPresenter.
     * Menginisialisasi presenter dengan model dan view, serta ukuran tile.
     *
     * @param tileSize Ukuran satu ubin/tile dalam piksel.
     * @param screenWidth Lebar layar permainan (dari GameScreen, tidak langsung digunakan di sini).
     * @param screenHeight Tinggi layar permainan (dari GameScreen, tidak langsung digunakan di sini).
     * @param view Objek LassoView yang akan digunakan untuk menggambar lasso.
     */
    public LassoPresenter(int tileSize, int screenWidth, int screenHeight, LassoView view) {
        this.tileSize = tileSize;
        this.model = new LassoModel(); // Membuat instance baru dari LassoModel
        this.view = view;              // Mengatur view
    }

    /**
     * Meluncurkan lasso dari posisi pemain menuju posisi mouse yang diklik.
     * Lasso hanya akan meluncur jika tidak sedang aktif atau dalam masa cooldown.
     *
     * @param playerX Posisi X pemain.
     * @param playerY Posisi Y pemain.
     * @param mouseX Posisi X mouse yang diklik.
     * @param mouseY Posisi Y mouse yang diklik.
     */
    public void launchLasso(int playerX, int playerY, int mouseX, int mouseY) {
        // Jika lasso sedang aktif atau dalam cooldown, abaikan perintah peluncuran
        if (model.isActive() || model.isOnCooldown()) {
            return;
        }

        // Hitung titik tengah pemain
        int playerCenterX = playerX + tileSize / 2;
        int playerCenterY = playerY + tileSize / 2;

        // Hitung vektor dari tengah pemain ke posisi mouse
        double deltaX = mouseX - playerCenterX;
        double deltaY = mouseY - playerCenterY;
        // Hitung jarak dari tengah pemain ke mouse
        double distanceToMouse = Math.sqrt(Math.pow(deltaX, 2) + Math.pow(deltaY, 2));

        int startX, startY; // Koordinat awal lasso

        // Jika jarak ke mouse lebih dari 0 (untuk menghindari pembagian nol)
        if (distanceToMouse > 0) {
            // Hitung vektor satuan (unit vector) ke arah mouse
            double unitVectorX = deltaX / distanceToMouse;
            double unitVectorY = deltaY / distanceToMouse;

            // Tentukan posisi awal lasso sedikit di luar pemain (berdasarkan playerRadius)
            startX = (int) (playerCenterX + unitVectorX * model.getPlayerRadius());
            startY = (int) (playerCenterY + unitVectorY * model.getPlayerRadius());

            // Tambahkan pergeseran tegak lurus (perpendicular shift) untuk visual (misal: dari tangan pemain)
            double perpendicularX = unitVectorY;
            double perpendicularY = -unitVectorX; // Vektor tegak lurus

            startX += (int) (perpendicularX * model.getLaunchShiftRight()); // Geser ke kanan (relatif terhadap arah lempar)
            startY += (int) (perpendicularY * model.getLaunchShiftRight()); // Geser ke kanan (relatif terhadap arah lempar)
            startY += (int) model.getLaunchShiftDown(); // Geser sedikit ke bawah untuk penyesuaian visual
        } else {
            // Jika mouse berada tepat di tengah pemain, set posisi awal lasso di tengah pemain
            startX = playerCenterX;
            startY = playerCenterY;
        }

        // Setel properti start, target, dan sudut di model lasso
        model.setStartX(startX);
        model.setStartY(startY);
        model.setTargetX(mouseX);
        model.setTargetY(mouseY);

        // Hitung ulang jarak total dan sudut lemparan dari posisi awal lasso ke target mouse
        double distance = Math.sqrt(Math.pow(model.getTargetX() - model.getStartX(), 2) + Math.pow(model.getTargetY() - model.getStartY(), 2));
        model.setLassoAngle(Math.atan2(model.getTargetY() - model.getStartY(), model.getTargetX() - model.getStartX()));

        // Koreksi posisi target jika jarak lemparan melebihi panjang maksimum lasso
        if (distance > model.getMaxLength()) {
            double ratio = model.getMaxLength() / distance; // Rasio untuk membatasi panjang
            model.setTargetX((int)(model.getStartX() + (model.getTargetX() - model.getStartX()) * ratio));
            model.setTargetY((int)(model.getStartY() + (model.getTargetY() - model.getStartY()) * ratio));
        }

        // Atur posisi akhir lasso (endX, endY) sama dengan posisi awal, dan panjang awal 0
        model.setEndX(model.getStartX());
        model.setEndY(model.getStartY());
        model.setCurrentLength(0);
        
        // Atur status lasso: aktif, sedang memanjang, tidak sedang menarik
        model.setActive(true);
        model.setExtending(true);
        model.setRetracting(false);
        this.caughtBall = null; // Pastikan tidak ada bola yang tertangkap dari sesi sebelumnya
    }

    /**
     * Memperbarui status dan posisi lasso setiap frame.
     * Mengelola fase memanjang, menarik kembali, dan deteksi tabrakan.
     *
     * @param skillBalls Daftar bola skill yang ada di layar untuk deteksi tabrakan.
     */
    public void update(List<SkillBallPresenter> skillBalls) {
        // Jika lasso dalam cooldown, hanya kurangi timer cooldown dan keluar
        if (model.isOnCooldown()) {
            model.decrementCooldownTimer();
            return;
        }

        // Jika lasso tidak aktif, tidak perlu update
        if (!model.isActive()) {
            return;
        }

        // Logika untuk fase memanjang
        if (model.isExtending()) {
            // Hitung jarak total dari start ke target (sudah dikoreksi jika melebihi maxLength)
            double totalDistance = Math.sqrt(Math.pow(model.getTargetX() - model.getStartX(), 2) + Math.pow(model.getTargetY() - model.getStartY(), 2));
            double speed = model.getLassoSpeed(); // Kecepatan gerakan lasso

            // Jika panjang lasso saat ini belum mencapai jarak target
            if (model.getCurrentLength() < totalDistance) {
                // Tambah panjang lasso sesuai kecepatan
                model.setCurrentLength(model.getCurrentLength() + (int)speed);
                // Hitung posisi endX dan endY berdasarkan panjang saat ini
                double ratio = model.getCurrentLength() / totalDistance;
                model.setEndX((int)(model.getStartX() + (model.getTargetX() - model.getStartX()) * ratio));
                model.setEndY((int)(model.getStartY() + (model.getTargetY() - model.getStartY()) * ratio));
                
                // Lakukan pengecekan tabrakan dengan bola skill
                checkBallCollision(skillBalls);
            } else {
                // Jika sudah mencapai jarak target, hentikan memanjang dan mulai menarik
                model.setExtending(false);
                model.setRetracting(true);
            }
        }

        // Logika untuk fase menarik kembali
        if (model.isRetracting()) {
            double speed = model.getLassoSpeed(); // Kecepatan menarik
            model.setCurrentLength(model.getCurrentLength() - (int)speed); // Kurangi panjang lasso

            // Jika panjang lasso sudah mencapai 0 (kembali ke pemain)
            if (model.getCurrentLength() <= 0) {
                // Setel semua status lasso menjadi tidak aktif
                model.setActive(false);
                model.setExtending(false);
                model.setRetracting(false);

                // Jika ada bola yang tertangkap
                if (caughtBall != null) {
                    caughtBall.moveToBasket(); // Perintahkan bola untuk bergerak ke keranjang
                    caughtBall = null;        // Hapus referensi bola yang tertangkap
                    model.startFullCooldown(); // Mulai cooldown penuh
                } else {
                    // Jika tidak ada bola tertangkap, mulai cooldown sebagian
                    model.startPartialCooldown();
                }
            } else {
                // Jika masih dalam proses menarik kembali
                // Hitung ulang posisi endX dan endY agar lasso tetap terhubung ke pemain
                double totalDistance = Math.sqrt(Math.pow(model.getTargetX() - model.getStartX(), 2) + Math.pow(model.getTargetY() - model.getStartY(), 2));
                double ratio = model.getCurrentLength() / totalDistance;
                model.setEndX((int)(model.getStartX() + (model.getTargetX() - model.getStartX()) * ratio));
                model.setEndY((int)(model.getStartY() + (model.getTargetY() - model.getStartY()) * ratio));

                // Jika ada bola yang tertangkap, perbarui posisi bola agar bergerak bersama lasso
                if (caughtBall != null) {
                    caughtBall.setX(model.getEndX() - caughtBall.getSize()/2);
                    caughtBall.setY(model.getEndY() - caughtBall.getSize()/2);
                }
            }
        }
    }

    /**
     * Menginstruksikan view untuk menggambar lasso.
     * Hanya menggambar jika lasso sedang aktif.
     *
     * @param g2 Objek Graphics2D untuk menggambar.
     */
    public void draw(Graphics2D g2) {
        // Hanya gambar jika lasso aktif
        if (!model.isActive()) {
            return;
        }
        
        // Panggil metode drawLasso di view, berikan semua data yang dibutuhkan dari model
        view.drawLasso(g2, model.getStartX(), model.getStartY(), model.getEndX(), model.getEndY(),
                       null, // View akan menggunakan gambar internalnya sendiri
                       model.getLassoHeadSize(), model.getLassoAngle());
    }

    /**
     * Memeriksa apakah lasso sedang aktif (sedang meluncur atau menarik).
     * @return true jika lasso aktif, false jika tidak.
     */
    public boolean isActive() {
        return model.isActive();
    }

    /**
     * Memeriksa apakah lasso sedang dalam masa cooldown.
     * @return true jika lasso dalam cooldown, false jika tidak.
     */
    public boolean isOnCooldown() {
        return model.isOnCooldown();
    }

    /**
     * Melakukan pengecekan tabrakan antara ujung lasso dengan bola-bola skill.
     * Jika lasso menangkap bola, lasso akan segera memulai fase penarikan.
     *
     * @param skillBalls Daftar SkillBallPresenter yang ada di layar.
     */
    private void checkBallCollision(List<SkillBallPresenter> skillBalls) {
        // Jika sudah ada bola yang tertangkap, tidak perlu cek lagi
        if (caughtBall != null) {
            return;
        }

        // Buat objek Rectangle yang merepresentasikan ujung lasso (kepala lasso)
        Rectangle lassoTip = new Rectangle(model.getEndX() - model.getLassoHeadSize() / 2,
                                           model.getEndY() - model.getLassoHeadSize() / 2,
                                           model.getLassoHeadSize(), model.getLassoHeadSize());

        // Iterasi melalui setiap bola skill
        for (SkillBallPresenter ballPresenter : skillBalls) {
            // Jika bola aktif dan ujung lasso bertabrakan dengan bola
            if (ballPresenter.isActive() && lassoTip.intersects(ballPresenter.getBounds())) {
                this.caughtBall = ballPresenter; // Tandai bola sebagai tertangkap
                model.setExtending(false);       // Hentikan fase memanjang
                model.setRetracting(true);       // Mulai fase menarik kembali
                // Langsung keluar dari loop setelah bola pertama tertangkap
                return;
            }
        }
    }

    /**
     * Mereset status lasso, membuatnya tidak aktif dan menghapus referensi bola yang tertangkap.
     * Ini harus dipanggil saat transisi keluar dari gameplay (misalnya, ke menu utama)
     * untuk memastikan lasso berada dalam kondisi bersih untuk sesi berikutnya.
     */
    public void resetLasso() {
        model.setActive(false);       // Lasso tidak aktif
        model.setExtending(false);    // Tidak memanjang
        model.setRetracting(false);   // Tidak menarik
        model.setCurrentLength(0);    // Panjang lasso direset ke nol
        model.resetCooldown();        // Memastikan cooldown juga direset
        this.caughtBall = null;       // Hapus referensi bola yang tertangkap
    }
}