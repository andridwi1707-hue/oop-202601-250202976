# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan

Pada minggu ini saya mengerjakan `AsetFactory` dengan membuat method `buat()` agar dapat membuat objek `Ruang`, `Laptop`, dan `AlatLab` sesuai jenis aset. Saya juga mengerjakan `LayananDenda` dengan menerapkan Strategy Pattern menggunakan `AturanDenda` yang dikirim melalui konstruktor. Selain itu saya membuat beberapa unit test pada folder `mahasiswa` untuk menguji fungsi-fungsi yang sudah saya kerjakan.

## Keputusan desain

Saya memutuskan menggunakan `AsetFactory` sebagai satu tempat untuk membuat semua objek aset agar pembuatan objek lebih rapi dan mudah digunakan. Pada `LayananDenda` saya menerima objek `AturanDenda` melalui konstruktor sehingga strategi perhitungan denda dapat diganti tanpa mengubah class tersebut. Untuk pengujian, saya memilih membuat test pada fungsi-fungsi utama seperti bentrok jadwal, penghapusan data, pengurutan data, dan pengelompokan aset karena menurut saya bagian tersebut paling penting untuk memastikan program berjalan dengan benar.

## Kendala

Kendala yang saya alami adalah memahami cara kerja Factory Pattern dan Strategy Pattern karena sebelumnya saya belum terbiasa menggunakan pola desain tersebut. Saya juga sempat mengalami error karena field `aturan` pada `LayananDenda` belum dibuat sehingga program tidak bisa dikompilasi. Setelah mencari penyebabnya dan memperbaiki implementasi sesuai petunjuk, program dapat berjalan dengan baik.

## Penggunaan AI

- **Alat yang dipakai:** ChatGPT
- **Bagian yang dibantu AI:** `AsetFactory`, `LayananDenda`, dan pembuatan unit test pada folder `mahasiswa`.
- **Prompt utama:**
  1. "Bantu implementasi AsetFactory sesuai ketentuan Week 10."
  2. "Jelaskan dan implementasikan Strategy Pattern pada LayananDenda."
  3. "Buat contoh unit test untuk JadwalPeminjaman."
- **Yang saya ubah atau tolak dari saran AI, dan alasannya:** Saya menyesuaikan beberapa bagian kode dengan constructor dan struktur project yang sudah diberikan dosen agar sesuai dengan implementasi yang ada.
- **Satu hal yang saya pahami lebih baik sekarang:** Saya lebih memahami perbedaan Factory Pattern dan Strategy Pattern serta manfaat unit test untuk memastikan fungsi program tetap berjalan dengan benar setelah ada perubahan.