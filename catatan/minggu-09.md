# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan

Pada minggu ini saya mengerjakan fitur **Exception Handling** pada project Aset-Pinjam. Saya mengubah class `PeminjamanBentrokException`, `KuotaHabisException`, dan `StatusTidakSahException` agar menghasilkan pesan exception yang lebih jelas. Saya juga mengimplementasikan method `ubahStatus()` pada class `Peminjaman` untuk memvalidasi perpindahan status sesuai aturan bisnis. Selain itu, saya mengerjakan method `ajukan()` pada class `JadwalPeminjaman` untuk melakukan pengecekan bentrok jadwal dan kuota peminjaman laptop sebelum data ditambahkan ke daftar.

## Keputusan desain

Saya memutuskan bahwa peminjaman dengan status **DIAJUKAN** tidak dihitung sebagai kuota laptop karena belum disetujui. Kuota hanya dihitung untuk peminjaman yang berstatus **DISETUJUI** atau **DIPINJAM**. Saya juga memutuskan bahwa peminjaman dengan status **DITOLAK** atau **DIBATALKAN** tidak lagi menempati jadwal sehingga tidak memengaruhi pengajuan peminjaman berikutnya.

## Kendala

Kendala yang saya alami adalah memahami aturan perpindahan status yang hanya memperbolehkan perpindahan tertentu. Saya juga sempat mengalami beberapa syntax error, terutama pada penempatan kurung kurawal, import class exception, dan penyusunan logika pada method `ubahStatus()` serta `ajukan()`. Setelah memperbaiki kesalahan tersebut dan menyesuaikan dengan aturan bisnis, program dapat berjalan dengan baik.

## Penggunaan AI

- **Alat yang dipakai:** ChatGPT
- **Bagian yang dibantu AI:** Implementasi `PeminjamanBentrokException`, `KuotaHabisException`, `StatusTidakSahException`, method `ubahStatus()`, method `ajukan()`, validasi kode, penjelasan error Java, dan penyusunan laporan praktikum.
- **Prompt utama:**
  1. "Bantu saya mengerjakan praktikum OOP Minggu 9 Exception Handling secara bertahap."
  2. "Ikuti aturan pada docs/aturan-bisnis.md dan sesuaikan implementasi dengan Minggu09ExceptionTest."
  3. "Bantu memperbaiki error Java yang muncul dan jelaskan dengan bahasa sederhana."
- **Yang saya ubah atau tolak dari saran AI, dan alasannya:** Saya menyesuaikan implementasi dengan template project, aturan bisnis, dan hasil pengujian yang diberikan dosen agar sesuai dengan kebutuhan praktikum.
- **Satu hal yang saya pahami lebih baik sekarang:** Saya lebih memahami cara menggunakan exception sebagai mekanisme penanganan kesalahan, membuat validasi perpindahan status, serta menerapkan pengecekan bentrok jadwal dan kuota peminjaman di Java.