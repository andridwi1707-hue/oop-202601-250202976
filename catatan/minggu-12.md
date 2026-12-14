# Catatan Minggu 12: REST API Dasar

## Yang saya kerjakan
Pada minggu ini saya membuat REST API sederhana untuk pengelolaan aset menggunakan Spring Boot. Saya menambahkan endpoint untuk membuat, mencari, dan menghapus aset sesuai kebutuhan tugas. Selain itu, saya juga membuat penanganan exception agar ketika aset tidak ditemukan API mengembalikan status HTTP 404 sesuai yang diharapkan oleh pengujian. Setelah beberapa kali mencoba dan memperbaiki kode, seluruh pengujian Minggu 12 berhasil lolos.

## Keputusan desain
Saya menggunakan `@RestControllerAdvice` sebagai tempat terpusat untuk menangani exception sehingga controller tetap lebih bersih dan hanya fokus pada proses request. Exception `AsetTidakDitemukanException` dipetakan menjadi respons HTTP 404 dengan objek `KesalahanApi` agar format respons selalu konsisten.

## Kendala
Kendala utama saya adalah pengujian selalu gagal karena exception yang dilempar masih menjadi `ServletException` dan bukan respons HTTP 404. Setelah mempelajari cara kerja `@ExceptionHandler` dan menyesuaikan isi `KesalahanApi`, akhirnya respons API sesuai dengan yang diharapkan dan seluruh test berhasil.

## Penggunaan AI
- **Alat yang dipakai:** ChatGPT
- **Bagian yang dibantu AI:** `GlobalExceptionHandler`, penjelasan error hasil pengujian, dan penyesuaian `KesalahanApi`.
- **Prompt utama:**
  1. "Kenapa Minggu12AsetApiTest gagal dan muncul ServletException?"
  2. "Bagaimana membuat GlobalExceptionHandler untuk AsetTidakDitemukanException?"
  3. "Kenapa response harus mengembalikan KesalahanApi agar test lolos?"
- **Yang saya ubah atau tolak dari saran AI, dan alasannya:** Saya menyesuaikan implementasi `KesalahanApi` dengan konstruktor yang sudah disediakan oleh dosen karena saran awal AI menggunakan parameter yang tidak sesuai dengan record pada proyek.
- **Satu hal yang saya pahami lebih baik sekarang:** Saya jadi lebih paham bahwa `@ExceptionHandler` digunakan untuk mengubah exception menjadi respons HTTP yang sesuai sehingga API tidak langsung melempar error ke client.