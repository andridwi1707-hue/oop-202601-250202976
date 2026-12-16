
# Catatan Minggu 13

## Yang saya kerjakan

- Menambahkan validasi pada `AsetRequest` menggunakan anotasi Jakarta Validation seperti `@NotNull` dan `@NotBlank`.
- Membuat `GlobalExceptionHandler` agar error API memiliki format JSON yang sama.
- Menambahkan penanganan error untuk aset tidak ditemukan, kode aset sudah ada, validasi request, dan `IllegalArgumentException`.
- Membuat endpoint laporan aset per jenis menggunakan Java Stream.
- Menguji API menggunakan script `scripts\uji.ps1 -Minggu 13` dan memperbaiki error yang muncul sampai semua pengujian berhasil.

## Keputusan desain

Saya menggunakan `@RestControllerAdvice` agar semua penanganan error berada di satu tempat sehingga controller tetap sederhana. Untuk laporan aset per jenis saya menggunakan Stream API karena lebih singkat dan sesuai materi minggu ini.

## Kendala

Awalnya beberapa pengujian gagal karena validasi dan format response belum sesuai dengan yang diminta. Saya mengecek stacktrace, menjalankan pengujian berulang kali, dan memastikan setiap error ditangani dengan benar sampai seluruh test berhasil.

## Penggunaan AI

**Tool:** ChatGPT

**Bagian yang dibantu:**
Membantu mencari penyebab error saat pengujian, menjelaskan stacktrace, dan memberi saran langkah pengecekan.

**Prompt utama:**
- `Kenapa test minggu 13 gagal?`
- `Tolong jelaskan error ini.`
- `Bagian mana yang harus dicek?`

**Yang saya ubah/tolak:**
Saya tidak langsung memakai semua saran AI. Beberapa saya sesuaikan lagi setelah melihat hasil build dan pengujian pada project.

**Pelajaran yang saya dapat:**
Saya belajar bahwa membaca stacktrace lebih efektif daripada langsung menebak penyebab error, sehingga proses debugging menjadi lebih cepat.