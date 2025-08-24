/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package model;

public class LassoModel extends Entity { // LassoModel mewarisi dari kelas Entity
    
    // --- Properti Posisi dan Status Lasso ---
    private int startX, startY;       // Koordinat awal (pangkal) lasso, biasanya dari pemain
    private int endX, endY;           // Koordinat akhir (ujung) lasso
    private boolean active;           // Status apakah lasso sedang aktif (dilemparkan atau ditarik)
    private int currentLength;        // Panjang lasso saat ini
    private int targetX, targetY;     // Target koordinat yang ingin dicapai lasso (untuk perhitungan arah)
    private boolean extending;        // Status apakah lasso sedang memanjang
    private boolean retracting;       // Status apakah lasso sedang menarik kembali
    private double lassoAngle;        // Sudut arah lemparan lasso dalam radian

    // --- Konstanta Pengaturan Lasso ---
    private final int maxLength;        // Panjang maksimum yang bisa dicapai lasso
    private final int lassoHeadSize;    // Ukuran kepala (ujung) lasso untuk deteksi tabrakan
    private final int lassoSpeed;       // Kecepatan lasso memanjang atau menarik kembali
    private final int playerRadius;     // Radius pemain, digunakan untuk penyesuaian posisi awal lasso
    private final int launchShiftRight; // Penyesuaian horizontal posisi awal lemparan lasso
    private final int launchShiftDown;  // Penyesuaian vertikal posisi awal lemparan lasso

    // --- Properti Cooldown Lasso ---
    private final int cooldownDuration; // Durasi cooldown penuh setelah lasso selesai digunakan
    private int cooldownTimer;          // Penghitung waktu cooldown

    /**
     * Konstruktor default untuk LassoModel.
     * Menginisialisasi properti lasso dengan nilai default dan konstanta.
     */
    public LassoModel() {
        // Memanggil konstruktor kelas induk (Entity)
        super(); 
        
        // Menginisialisasi konstanta lasso
        this.maxLength = 250;       // Lasso bisa memanjang hingga 250 unit
        this.lassoHeadSize = 48;    // Kepala lasso berukuran 48x48 piksel
        this.lassoSpeed = 8;        // Lasso bergerak 8 unit per update
        this.playerRadius = 50;     // Radius pemain 50 unit (digunakan untuk offset)
        this.launchShiftRight = 5;  // Geser 5 unit ke kanan dari pemain saat meluncur
        this.launchShiftDown = 5;   // Geser 5 unit ke bawah dari pemain saat meluncur
        this.cooldownDuration = 60; // Cooldown penuh 60 frame (sekitar 1 detik jika FPS 60)

        // Menginisialisasi status awal lasso
        this.active = false;      // Lasso tidak aktif
        this.extending = false;   // Lasso tidak sedang memanjang
        this.retracting = false;  // Lasso tidak sedang menarik
        this.cooldownTimer = 0;   // Timer cooldown dimulai dari 0 (tidak cooldown)
        this.currentLength = 0;   // Panjang lasso awal 0
        this.lassoAngle = 0;      // Sudut awal 0
        
        // Mengatur solidArea untuk lasso. Ini akan diperbarui di updateLassoPosition.
        // Ukuran solidArea disesuaikan dengan lassoHeadSize
        this.solidArea.width = lassoHeadSize;
        this.solidArea.height = lassoHeadSize;
    }

    // --- Metode Getters (Pengambil Nilai) ---
    public int getStartX() { return startX; } 
    public int getStartY() { return startY; } 
    public int getEndX() { return endX; } 
    public int getEndY() { return endY; } 
    public boolean isActive() { return active; } 
    public int getCurrentLength() { return currentLength; } 
    public int getTargetX() { return targetX; } 
    public int getTargetY() { return targetY; } 
    public boolean isExtending() { return extending; } 
    public boolean isRetracting() { return retracting; } 
    public int getMaxLength() { return maxLength; } 
    public int getLassoHeadSize() { return lassoHeadSize; } 
    public double getLassoAngle() { return lassoAngle; } 
    public boolean isOnCooldown() { return cooldownTimer > 0; } 
    public int getLassoSpeed() { return lassoSpeed; } 
    public int getPlayerRadius() { return playerRadius; } 
    public int getLaunchShiftRight() { return launchShiftRight; } 
    public int getLaunchShiftDown() { return launchShiftDown; } 

    // --- Metode Setters (Pengatur Nilai) ---
    public void setStartX(int startX) { this.startX = startX; } 
    public void setStartY(int startY) { this.startY = startY; } 
    public void setEndX(int endX) { this.endX = endX; } 
    public void setEndY(int endY) { this.endY = endY; } 
    public void setActive(boolean active) { this.active = active; } 
    public void setCurrentLength(int currentLength) { this.currentLength = currentLength; } 
    public void setTargetX(int targetX) { this.targetX = targetX; } 
    public void setTargetY(int targetY) { this.targetY = targetY; } 
    public void setExtending(boolean extending) { this.extending = extending; } 
    public void setRetracting(boolean retracting) { this.retracting = retracting; } 
    public void setLassoAngle(double lassoAngle) { this.lassoAngle = lassoAngle; } 

    // --- Metode Cooldown Lasso ---
    /**
     * Memulai cooldown penuh untuk lasso.
     */
    public void startFullCooldown() { 
        this.cooldownTimer = cooldownDuration; 
    } 

    /**
     * Memulai cooldown sebagian (setengah dari durasi penuh) untuk lasso.
     */
    public void startPartialCooldown() { 
        this.cooldownTimer = cooldownDuration / 2; 
    } 

    /**
     * Mengurangi timer cooldown setiap frame.
     */
    public void decrementCooldownTimer() { 
        if (cooldownTimer > 0) { 
            cooldownTimer--; 
        } 
    } 

    /**
     * Mereset timer cooldown menjadi 0.
     */
    public void resetCooldown() { 
        this.cooldownTimer = 0; 
    } 
    
    /**
     * Memperbarui posisi lasso berdasarkan status memanjang/menarik dan sudutnya.
     * Metode ini memanfaatkan properti x, y, dan speed yang diwarisi dari Entity,
     * namun posisi akhir lasso (endX, endY) dihitung secara terpisah.
     */
    public void updateLassoPosition() {
        if (extending) {
            currentLength += lassoSpeed; // Lasso memanjang
            // Jika mencapai panjang maksimum, hentikan memanjang dan mulai menarik
            if (currentLength >= maxLength) {
                currentLength = maxLength;
                extending = false;
                retracting = true; 
            }
        } else if (retracting) {
            currentLength -= lassoSpeed; // Lasso menarik kembali
            // Jika mencapai panjang 0, hentikan menarik, set tidak aktif, dan mulai cooldown penuh
            if (currentLength <= 0) {
                currentLength = 0;
                retracting = false;
                active = false; 
                startFullCooldown(); // Memulai cooldown setelah lasso selesai ditarik
            }
        }
        
        // Menghitung koordinat akhir (ujung) lasso berdasarkan posisi awal, panjang saat ini, dan sudut
        // Menggunakan rumus trigonometri: x = r * cos(theta), y = r * sin(theta)
        endX = (int) (startX + currentLength * Math.cos(lassoAngle));
        endY = (int) (startY + currentLength * Math.sin(lassoAngle));
        
        // Mengatur ulang lokasi area solid (collision box) lasso
        // Area solid ditempatkan di sekitar ujung lasso (kepala lasso)
        this.solidArea.setLocation(endX - lassoHeadSize / 2, endY - lassoHeadSize / 2);
    }
}