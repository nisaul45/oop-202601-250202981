# Asumsi dan Keputusan Desain

Isi bagian ini sendiri. Satu entri per keputusan. Dinilai dari kejelasan alasan dan konsistensi dengan kode dan tes Anda,
bukan dari jawaban "benar".

Format tiap entri:

```
## A-NN: judul singkat
- Pertanyaan: ...
- Keputusan: ...
- Alasan: ...
- Dampak ke kode: ... (kelas/metode)
- Tes yang membuktikan: ... (nama tes di folder mahasiswa/)
```

## Aturan ambigu dari docs/aturan-bisnis.md

Salin setiap pertanyaan ambigu (nomor 1 sampai 7) ke sini dan jawab. Contoh:

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: Tidak bentrok.
- Alasan: Karena pada rentang waktu diperlakukan setengah terbuka waktu mulai ikut dihitung, waktu selesai tidak.
- Dampak ke kode: JadwalPeminjaman.bentrok memakai isBefore dan hanya membandingkan aset dengan kode yang sama.
- Tes yang membuktikan: selesaiSamaDenganMulai_tidakBentrok() pada BatasBentrokTest.

## Asumsi lain

Tambahkan di sini keputusan lain yang Anda ambil: rumus denda progresif, perubahan skema database, format error API, dan seterusnya.

## A-02: denda progresif
- Pertanyaan: Bagaimana rumus denda progresif?
- Keputusan: Menggunakan rumus denda flat ditambah kuadeat jumlah hari keterlambatan.
- Alasan: Agar denda semakin besar ketika jumlah hari keterlambatan bertambah.
- Dampak ke kode: DendaProgresif.hitung  mengembalikan 0 untuk 0 hari, selain itu aset.hitungDenda(hari) + (long) hari * hari.
