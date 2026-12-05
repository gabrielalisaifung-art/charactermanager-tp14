Character Manager – TP8

Java Visual (SIH-6406)

Universitas Prima Indonesia (UNPRI)
Dosen: Dr. Evta Indra

TP8 – Implementasi GUI dan Analisis MVC

A. Implementasi MainWindow

Aplikasi Character Manager dibuat menggunakan Java Swing. MainWindow merupakan class yang mewarisi JFrame dan berfungsi untuk menampilkan daftar karakter dalam sebuah jendela aplikasi.

Data karakter ditampilkan secara dinamis menggunakan perulangan (for-each), sehingga jumlah JLabel menyesuaikan jumlah karakter yang tersimpan.

B. Data Karakter dan Statistik

Aplikasi memiliki lima karakter:

Nama| Tipe| Level
Arthas| WARRIOR| 20
Luna| MAGE| 30
Robin| ARCHER| 15
Elena| HEALER| 25
Drake| WARRIOR| 40

Statistik rata-rata level:

Total level = 130
Jumlah karakter = 5
Rata-rata level = 130 / 5 = 26,00

C. Screenshot Aplikasi

1. Sebelum perubahan data (3 karakter)

"Screenshot sebelum perubahan" (![alt text](<Screenshot 2026-12-06 011847.png>))

Rata-rata level: 21,67.

2. Sesudah perubahan data (5 karakter)

"Screenshot sesudah perubahan" (![alt text](<Screenshot 2026-12-06 011654.png>))

Rata-rata level: 26,00.

D. Penjelasan Aliran Data dan MVC

Aliran data dimulai dari Main.java yang membuat objek karakter dan memasukkannya ke dalam CharacterManager. CharacterManager bertugas menyimpan dan mengelola data karakter menggunakan ArrayList. Selanjutnya, MainWindow mengambil data dari CharacterManager dan menampilkannya menggunakan JLabel melalui perulangan. Alur ini menunjukkan pemisahan antara Model yang mengelola data dan View yang bertugas menampilkan informasi kepada pengguna, sedangkan Main berperan sebagai penghubung awal untuk membuat dan menjalankan aplikasi.

E. Karakter Baru dan Alasan Pemilihan

1. Elena (HEALER, Level 25)
   Dipilih sebagai karakter penyembuh yang memiliki level menengah agar variasi karakter lebih menarik.

2. Drake (WARRIOR, Level 40)
   Dipilih sebagai karakter petarung dengan level lebih tinggi untuk menunjukkan variasi kekuatan karakter.

F. Analisis GUI dan MVC

Dokumentasi analisis lengkap terdapat pada Google Docs berikut:

[https://docs.google.com/document/d/1S4mLBetfWFfwNEzcq9Q2mUtsxNI686x-/edit?usp=drivesdk&ouid=105161267272499409481&rtpof=true&sd=true]

---

Mata Kuliah: Java Visual
Tugas: Character Manager Sprint #3 – TP8