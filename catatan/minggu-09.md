# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan
Pada minggu ini saya mengerjakan tiga exception, yaitu PeminjamanBentrokException, KuotaHabisException, dan StatusTidakSahException. Lalu saya juga mengerjakan validasi pengajuan peminjaman di JadwalPeminjaman dan mengerjakan ubahStatus peminjaman pada kelas Peminjaman. 

## Keputusan desain
Untuk ubahStatus, saya pakai EnumMap dan EnumSet biar daftar status yang boleh dituju lebih mudah diatur. Saya juga mengikuti aturan bahwa status DIAJUKAN tidak boleh langsung berpindah ke DIBATALKAN.

## Kendala
Sempat bingung memahami hubungan antar exception, validasi peminjaman, dan perpindahan status. Awalnya saya memasukan dibatalkan sebagai status tujuan dari diajukan, tapi setelah lihat lagi aturan bisnis, perpindahan itu tidak diperbolehkan.

## Penggunaan AI
- Alat yang dipakai: claude
- Bagian yang dibantu AI: `JadwalPeminjaman.ajukan` dan juga `Peminjaman.ubahStatus`
- Prompt utama: Apa saja langkah yang harus dilakukan?, Kode ini (ketiga exception) sudah sesuai?, dan Apakah status pada peminjaman.java sudah sesuai dengan docs/aturan-bisnis.md?
- Yang saya ubah atau tolak dari saran AI, dan alasannya: saya ubah daftar perpindahan status agar sesuai dengan aturan bisnis.
- Satu hal yang saya pahami lebih baik sekarang: Saya lebih paham penggunaan exception untuk menangani kesalahan dan pentingnya memeriksa aturan perpindahan status sebelum mengubah status peminjaman.
