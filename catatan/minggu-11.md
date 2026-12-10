# Catatan Minggu 11: DAO dan JDBC

## Yang saya kerjakan

Pada minggu ini saya mempelajari dan mengimplementasikan pola **DAO (Data Access Object)** menggunakan **JDBC**. Saya membuat `JdbcAsetDAO` dan `JdbcPeminjamanDAO` untuk melakukan operasi CRUD pada database PostgreSQL. Seluruh query menggunakan `PreparedStatement`, objek aset dibuat melalui `AsetFactory`, dan setiap `SQLException` dibungkus menjadi `DataAksesException`. Setelah implementasi selesai, saya menghubungkan aplikasi ke PostgreSQL menggunakan Docker dan menjalankan seluruh pengujian Minggu 11 hingga berhasil.

## Keputusan desain

Saya menggunakan `PreparedStatement` agar query lebih aman dan sesuai ketentuan tugas. Seluruh akses database ditempatkan di kelas DAO sehingga logika akses data terpisah dari logika bisnis aplikasi.

## Kendala

Saya mengalami kendala saat mengonfigurasi Docker, WSL, dan environment variable (`DB_URL`, `DB_USER`, dan `DB_PASSWORD`) sehingga pengujian Minggu 11 awalnya tidak berjalan. Setelah konfigurasi diperbaiki, seluruh pengujian berhasil dijalankan.

## Penggunaan AI

- **Alat:** ChatGPT
- **Bagian yang dibantu:** Penjelasan konsep DAO dan JDBC, implementasi method pada DAO, serta membantu mencari penyebab error saat konfigurasi Docker, PostgreSQL, dan pengujian.
- **Prompt utama:** Membantu mengimplementasikan DAO menggunakan JDBC sesuai ketentuan Minggu 11 serta memperbaiki error konfigurasi database.
- **Yang saya ubah/tolak:** Saya menyesuaikan implementasi agar sesuai dengan struktur project dan ketentuan pengujian dosen.
- **Satu hal yang saya pelajari:** Saya memahami bagaimana pola DAO memisahkan akses database dari logika aplikasi serta cara menggunakan JDBC untuk menghubungkan aplikasi Java dengan PostgreSQL.