# Cara Menjalankan Game

## 1. Unduh dan Siapkan JDBC Connector

Untuk menggunakan database pada program Java, diperlukan Java Database Connectivity (JDBC). JDBC bertugas menyediakan koneksi ke database sehingga datanya dapat diakses dan dikelola menggunakan program Java.

* JDBC dapat diunduh pada tautan berikut:
  [MySQL Community Downloads](https://dev.mysql.com/downloads/connector/j/)
  Pilih operating system: **"Platform Independent"**, lalu download file **ZIP Archive**.

* Jika muncul perintah untuk Login atau Sign Up, langsung **skip saja** dengan mengklik link:
  **“No thanks, just start my download.”**

* Setelah ZIP selesai diunduh:

  * **Extract** file ZIP
  * Ambil file bernama `mysql-connector-j-9.2.0.jar`
  * Simpan file tersebut ke dalam folder proyek di path berikut:

    lib/mysql-connector-j-9.2.0.jar


## 2. Buka Terminal atau Command Prompt

Navigasi ke direktori root proyek game menggunakan perintah:

cd path\ke\direktori\proyek


## 3. Kompilasi Kode Java dan Jalankan Game

javac -cp ".;lib\mysql-connector-j-9.2.0.jar" -d out (Get-ChildItem -Recurse -Filter *.java -Path src | ForEach-Object { $_.FullName })
Copy-Item -Path "src/assets" -Destination "out" -Recurse -Force
java -cp "out;lib\mysql-connector-j-9.2.0.jar" app.App


**Catatan:** Jika menggunakan sistem operasi selain Windows atau terminal seperti bash/zsh, sesuaikan pemisah classpath (`;`) menjadi (`:`) dan gunakan perintah `find` atau `javac` yang sesuai.

Contoh di Linux/macOS:

javac -cp ".:lib/mysql-connector-j-9.2.0.jar" -d out $(find src -name "*.java")
java -cp "out:lib/mysql-connector-j-9.2.0.jar" app.App

