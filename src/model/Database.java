/**
 * Saya Yazid Madarizel dengan NIM 2305328 mengerjakan soal TMD
 * dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya 
 * maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.
 */

package model;

import java.sql.Connection; // Digunakan untuk membuat koneksi ke database
import java.sql.DriverManager; // Digunakan untuk mengelola driver JDBC
import java.sql.ResultSet; // Digunakan untuk menyimpan hasil dari query SELECT
import java.sql.SQLException; // Digunakan untuk menangani pengecualian SQL
import java.sql.Statement; // Digunakan untuk mengeksekusi pernyataan SQL

public class Database {
    private Connection connection; // Objek Connection untuk menjaga koneksi ke database
    private Statement statement;   // Objek Statement untuk mengeksekusi query SQL

    // Konstanta untuk detail koneksi database
    private static final String DB_URL = "jdbc:mysql://localhost:3306/"; // URL tanpa nama database
    private static final String DB_NAME = "db_score"; // Nama database yang ditentukan: db_score
    private static final String USER = "root";       // Username database
    private static final String PASS = "";           // Password database (kosong jika tidak ada)

    // Konstruktor untuk kelas Database.
 
    public Database() {
        try {
            // Pertama, coba koneksi tanpa menentukan database untuk membuat database jika belum ada.
            Connection tempConnection = DriverManager.getConnection(DB_URL, USER, PASS);
            Statement tempStatement = tempConnection.createStatement();
            // Panggil metode untuk membuat database 'db_score' jika belum ada
            createDatabaseIfNotExists(tempStatement, DB_NAME);
            tempStatement.close();  // Tutup statement sementara
            tempConnection.close(); // Tutup koneksi sementara

            // Sekarang, lakukan koneksi ke database 'db_score' yang spesifik
            connection = DriverManager.getConnection(DB_URL + DB_NAME, USER, PASS);
            statement = connection.createStatement();

            // Pastikan tabel 'thasil' ada di dalam database 'db_score'
            createTableIfNotExists();
            insertInitialData(); // Call this after table creation

        } catch (SQLException e) {
            // Menangani kesalahan koneksi database
            System.err.println("Kesalahan koneksi database: " + e.getMessage());
            // Lemparkan RuntimeException agar aplikasi berhenti jika koneksi gagal total
            throw new RuntimeException(e);
        }
    }

    // Membuat database yang ditentukan jika belum ada.
    
    private void createDatabaseIfNotExists(Statement stmt, String databaseName) {
        try {
            String createDbSQL = "CREATE DATABASE IF NOT EXISTS " + databaseName;
            stmt.executeUpdate(createDbSQL);

        } catch (SQLException e) {
            // Menangani kesalahan saat membuat database
            System.err.println("Kesalahan saat membuat database: " + e.getMessage());
            // Log kesalahan, namun eksekusi mungkin tetap berlanjut
        }
    }

    // Membuat tabel 'thasil' di database jika tabel tersebut belum ada.
     
    private void createTableIfNotExists() {
        try {
            // Pernyataan SQL untuk membuat tabel 'thasil'.
            // id: Primary Key, auto-increment.
            // username: String, tidak boleh null, harus unik.
            // skor: Integer, tidak boleh null, default 0.
            // count: Integer, tidak boleh null, default 0.
            String createTableSQL = "CREATE TABLE IF NOT EXISTS thasil (" +
                                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                                    "username VARCHAR(255) NOT NULL UNIQUE, " +
                                    "skor INT NOT NULL DEFAULT 0, " +
                                    "count INT NOT NULL DEFAULT 0" +
                                    ")";
            // Eksekusi pernyataan SQL untuk membuat tabel
            statement.executeUpdate(createTableSQL);

        } catch (SQLException e) {
            // Menangani kesalahan saat membuat tabel
            System.err.println("Kesalahan saat membuat tabel: " + e.getMessage());
        }
    }

    // Memasukkan data awal ke tabel 'thasil' hanya jika username belum ada.
     
    private void insertInitialData() {
        try {
            String[] users = {"alice", "bob", "charlie", "david", "eve", "frank", "grace", "heidi"};
            int[] scores = {1000, 800, 1200, 900, 750, 1100, 950, 850};
            int[] counts = {15, 14, 26, 25, 13, 15, 14, 22};

            for (int i = 0; i < users.length; i++) {
                String username = users[i];
                int skor = scores[i];
                int count = counts[i];

                // Check if the username already exists
                String checkExistenceSQL = "SELECT COUNT(*) FROM thasil WHERE username = '" + username + "'";
                ResultSet rs = statement.executeQuery(checkExistenceSQL);
                rs.next();
                if (rs.getInt(1) == 0) { // If count is 0, username does not exist
                    String insertSQL = "INSERT INTO thasil (username, skor, count) VALUES ('" +
                                       username + "', " + skor + ", " + count + ")";
                    statement.executeUpdate(insertSQL);
                }
                rs.close();
            }
       

        } catch (SQLException e) {
            System.err.println("Kesalahan saat menyisipkan data awal: " + e.getMessage());
        }
    }

    // Mengeksekusi query SQL bertipe SELECT.
     
    public ResultSet selectQuery(String sql) {
        try {
            return statement.executeQuery(sql);
        } catch (SQLException e) {
            // Menangani kesalahan saat mengeksekusi query SELECT
            System.err.println("Kesalahan query SELECT: " + e.getMessage());
            throw new RuntimeException(e); // Lemparkan RuntimeException
        }
    }

    // Mengeksekusi query SQL bertipe INSERT, UPDATE, atau DELETE.
     
    public int insertUpdateDeleteQuery(String sql) {
        try {
            return statement.executeUpdate(sql);
        } catch (SQLException e) {
            // Menangani kesalahan saat mengeksekusi query INSERT/UPDATE/DELETE
            System.err.println("Kesalahan query INSERT/UPDATE/DELETE: " + e.getMessage());
            throw new RuntimeException(e); // Lemparkan RuntimeException
        }
    }

    // Menutup koneksi database dan statement.
   
    public void closeConnection() {
        try {
            // Tutup Statement jika tidak null
            if (statement != null) {
                statement.close();
            }
            // Tutup Connection jika tidak null
            if (connection != null) {
                connection.close();
            }
      
        } catch (SQLException e) {
            // Menangani kesalahan saat menutup koneksi
            System.err.println("Kesalahan saat menutup koneksi: " + e.getMessage());
        }
    }

   

    // Mengembalikan objek Statement yang digunakan untuk interaksi database.
 
    public Statement getStatement() {
        return statement;
    }

    // Mengembalikan objek Connection yang digunakan untuk koneksi database.
    
    public Connection getConnection() {
        return connection;
    }
}