# Character Manager v0.8 — TP19

Mata Kuliah: Java Visual (SIH-6406)  
Program Studi: Sistem Informasi  
Tahun Akademik: 2026/2027  
Nama: Tan Lisaifung Gambriela  
NIM: [253303621288]  
Kelas: [3 pagi B]  
Dosen: Dr. Evta Indra

## Deskripsi

Character Manager v0.8 merupakan pengembangan aplikasi JavaFX dari Sprint #7/v0.7.
Aplikasi menerapkan pemisahan View (FXML), Controller (event dan koordinasi UI),
dan Model (aturan serta pengelolaan data karakter).

## Teknologi

- Java 17
- JavaFX 21.0.2
- Maven
- FXML

## Struktur folder

```text
src/main/
├── java/com/unpri/charactermanager/
│   ├── CharacterManagerApp.java
│   ├── model/
│   │   ├── Character.java
│   │   ├── CharacterType.java
│   │   └── CharacterManager.java
│   └── view/
│       └── CharacterController.java
└── resources/com/unpri/charactermanager/view/
    └── CharacterView.fxml
```

## Fitur TP19

1. Counter nama memperlihatkan jumlah karakter `/20` melalui `textProperty()` listener.
2. Tombol Simpan nonaktif saat nama kosong atau lebih dari 20 karakter.
3. Pesan sebelumnya dibersihkan saat pengguna mengetik.
4. Enter pada kolom nama dan tombol Simpan menjalankan `handleSave()`.
5. Escape pada kolom nama mengosongkan form melalui `resetForm()`.
6. Kartu memiliki hover, pilihan, dan status detail.
7. Hover tidak mengubah warna kartu yang sedang terpilih.
8. Filter role memanggil `CharacterManager.findByType()`.
9. Header menampilkan jumlah hasil filter dari total karakter.
10. Klik ganda kartu menyalin nama ke kolom nama dan memindahkan fokus.
11. Tombol Hapus hanya aktif jika ada kartu terpilih dan meminta Model menjalankan `removeCharacter(String)`.
12. Fitur mini-challenge tambahan: **batas nama langsung pada counter**. Saat panjang nama melewati 20 karakter, tombol Simpan dinonaktifkan; validasi tetap diperiksa lagi saat penyimpanan.

## Peta handler

| Event | Node | Cara mendaftar | Method |
|---|---|---|---|
| ActionEvent | saveButton | FXML `onAction` | `handleSave()` |
| ActionEvent | nameField | FXML `onAction` | `handleSave()` |
| ActionEvent | Reset Form | FXML `onAction` | `handleReset()` |
| KeyEvent | nameField | FXML `onKeyPressed` | `handleNameKey(KeyEvent)` |
| ActionEvent | filterCombo | FXML `onAction` | `handleFilter()` |
| ActionEvent | deleteButton | FXML `onAction` | `handleDelete()` |
| MouseEvent entered | kartu VBox | `setOnMouseEntered` | lambda hover |
| MouseEvent exited | kartu VBox | `setOnMouseExited` | lambda restore style |
| MouseEvent clicked | kartu VBox | `setOnMouseClicked` | `selectCharacter()` dan aksi klik ganda |
| Change | nameField.textProperty | `addListener` | listener counter dan validasi UI |

## Tabel pengujian TP19

Isi kolom hasil nyata setelah menjalankan setiap pengujian. Jangan mengubah hasil menjadi “Lulus” sebelum benar-benar dicoba.

| No. | Aksi | Hasil diharapkan | Hasil nyata | Konsep event |
|---:|---|---|---|---|
| 1 | Ketik `Ari` | Counter menjadi 3/20 dan Simpan aktif | Belum diuji | ChangeListener |
| 2 | Hapus seluruh teks nama | Counter 0/20 dan Simpan nonaktif | Belum diuji | ChangeListener |
| 3 | Ketik nama setelah pesan error tampil | Pesan error dibersihkan | Belum diuji | ChangeListener |
| 4 | Klik Simpan dengan nama valid | Karakter baru muncul sebagai kartu | Belum diuji | ActionEvent |
| 5 | Tekan Enter di kolom nama dengan input valid | Proses simpan berjalan | Belum diuji | ActionEvent |
| 6 | Tekan Escape di kolom nama | Form dikosongkan dan nilai awal dipulihkan | Belum diuji | KeyEvent |
| 7 | Arahkan pointer ke kartu biasa | Warna hover tampil | Belum diuji | MouseEvent entered |
| 8 | Pindahkan pointer dari kartu | Warna normal dipulihkan | Belum diuji | MouseEvent exited |
| 9 | Klik satu kartu | Kartu menjadi terpilih dan status detail tampil | Belum diuji | MouseEvent clicked |
| 10 | Klik kartu terpilih lalu arahkan pointer | Warna pilihan tidak ditimpa hover | Belum diuji | MouseEvent |
| 11 | Pilih role MAGE pada filter | Hanya kartu MAGE tampil | Belum diuji | ActionEvent + Model |
| 12 | Pilih Semua Role | Semua kartu tampil kembali | Belum diuji | ActionEvent |
| 13 | Klik ganda kartu | Nama disalin ke nameField dan fokus berpindah | Belum diuji | MouseEvent click count |
| 14 | Pilih kartu lalu klik Hapus | Karakter dihapus melalui Model | Belum diuji | ActionEvent |
| 15 | Tidak memilih kartu | Tombol Hapus nonaktif | Belum diuji | State UI |
| 16 | Ketik nama lebih dari 20 karakter | Tombol Simpan nonaktif | Belum diuji | ChangeListener |
| 17 | Pilih filter ketika daftar kosong | Tidak terjadi NullPointerException | Belum diuji | Guard null |

## Regresi v0.7

| Area regresi | Pemeriksaan | Status aktual | Catatan/perbaikan |
|---|---|---|---|
| Tambah karakter | Data baru masuk dan kartu tampil | Belum diuji | Jalankan kasus 4 |
| Validasi nama | Kosong, panjang, format, duplikat ditolak | Belum diuji | Validasi tetap ada di Controller dan Model |
| Batas 20 karakter | Karakter ke-21 ditolak Model | Belum diuji | `addCharacter()` memeriksa kapasitas |
| Level dan role | Nilai level dan aturan MAGE tetap berlaku | Belum diuji | Constructor Character tetap digunakan |
| Total dan rata-rata | Label statistik diperbarui | Belum diuji | `refreshList()` |

## Empat screenshot yang wajib dilampirkan

Simpan hasil screenshot asli dari aplikasi yang berjalan ke folder `screenshots/`.

1. `c:\Users\TUF GAMING\OneDrive\Pictures\Screenshots\Screenshot 2026-12-06 004351.png` — counter nama aktif.
2. `c:\Users\TUF GAMING\OneDrive\Pictures\Screenshots\Screenshot 2026-12-06 004544.png` — pointer berada di atas kartu.
3. `c:\Users\TUF GAMING\OneDrive\Pictures\Screenshots\Screenshot 2026-12-06 005854.png` — kartu terpilih dan status detail terlihat.
4. `c:\aifung\tp19-filter.png.jpeg` — filter role aktif dan header `n dari total`.

> Screenshot belum disertakan dalam paket ini. Ambil screenshot setelah aplikasi berhasil dijalankan; jangan gunakan gambar ilustrasi sebagai bukti pengujian.

## Analisis Bagian D — Google Docs

Dokumen analisis: **[https://docs.google.com/document/d/11A4NjBLIdXqLVs3JBSz5h9Hv0W5Pv6s3/edit?usp=drivesdk&ouid=115604189359564607117&rtpof=true&sd=true]**

Nama dokumen: `JavaVisual_TP19_[253303621288]_[Tan Lisaifung Gambriela]`  
Akses: Anyone with the link — Viewer.

## Menjalankan aplikasi

Dari direktori yang berisi `pom.xml`, jalankan:

```bash
mvn clean javafx:run
```

Jika perintah `mvn` belum dikenali pada Windows, gunakan lokasi Maven yang telah terpasang, misalnya:

```bash
"C:\Program Files\apache\apache-maven-3.10.3\bin\mvn.cmd" clean javafx:run
```

## Catatan arsitektur dan kompromi

- **View/FXML** mendefinisikan komponen, `fx:id`, dan deklarasi handler.
- **Controller** menangani event UI, validasi masukan untuk pengalaman pengguna, dan memperbarui tampilan.
- **Model** memiliki koleksi karakter dan operasi `findByType`, `removeCharacter`, `addCharacter`, serta perhitungan statistik.
- Styling kartu masih menggunakan `setStyle()` di Controller. TP22 diharapkan memindahkan aturan tampilan ke CSS.
- Controller masih memanggil Model secara langsung. Pada tahap database, akses data dapat dipisahkan melalui repository/service agar Controller tidak bergantung langsung pada penyimpanan.

## Riwayat commit yang disarankan

Lakukan commit terpisah setelah setiap tahap benar-benar selesai dan diuji:

```text
feat: add TP19 FXML controls and event bindings
feat: implement name counter and form listener
feat: add character card hover and selection events
feat: implement role filter through model
feat: add double click and delete character actions
docs: add TP19 tests screenshots and event analysis
```
