# Catatan Minggu 07: Koleksi

## Yang saya kerjakan
Saya melengkapi kelas `JadwalPeminjaman` dengan empat metode yaitu ada bentrok, semuaurutmulai, peraset dan hapus. Selanjutnya, saya juga menulis `BatasBentrokTest` untuk menguji perilaku bentrok di batas waktu.

## Keputusan desain
Pada struktur data saya memakai satu `List`. Method `perAset` membuat `Map` baru setiap dipanggil, jadi tidak ada dua struktur data yang harus dijaga agar tetap sama. 

## Kendala
Saya bingung menentukan batas waktu bentrok dan saat `BatasBentrokTest` dites tidak muncul karens masih makai file bawaan @Disabled.

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: method pada `JadwalPeminjaman` dan struktur `BatasBentroktest`
- Prompt utama: Jelaskan tahapan apa saja yang harus dilakukan? dan Apakah kode sudah sesuai? (untuk `JadwalPeminjaman` dan `BatasBentrokTest`).
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Bagian method, saya ganti jadi `getAset().getKode()` agar sesuai.
- Satu hal yang saya pahami lebih baik sekarang: Tentang dua peminjaman bentrok hanya jika waktu mulai yang satu lebih awal dari waktu selesai yang lain, dan sebaliknya terus juga ada dimana list cocok untuk menyimpan data apa adanya, sedangkan Map cocok untuk mengelompokkan data berdasarkan kunci.
