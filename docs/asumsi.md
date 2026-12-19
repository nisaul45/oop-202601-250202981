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
- Keputusan: Menggunakan rumus denda flat ditambah kuadrat jumlah hari keterlambatan.
- Alasan: Agar denda semakin besar ketika jumlah hari keterlambatan bertambah.
- Dampak ke kode: DendaProgresif.hitung  mengembalikan 0 untuk 0 hari, selain itu aset.hitungDenda(hari) + (long) hari * hari.
- Tes yang membuktikan: di Minggu05AbstraksiTest.dendaProgresifMemenuhiSyaratMinimal 

## A-03: status yang menempati jadwal dan dihitung kuota
- Pertanyaan: Apakah DITOLAK atau DIBATALKAN masih menempati jadwal? Apakah DIAJUKAN dihitung dalam kuota?
- Keputusan: Status DITOLAK dan DIBATALKAN tidak menempati jadwal. Status DIAJUKAN tidak dihitung dalam kuota laptop. Kuota hanya menghitung status DISETUJUI dan DIPINJAM.
- Alasan: Pengajuan yang ditolak atau dibatalkan tidak lagi menggunakan aset. Pengajuan yang belum disetujui juga belum termasuk peminjaman aktif.
- Dampak ke kode: `JadwalPeminjaman.bentrok` mengabaikan status DITOLAK dan DIBATALKAN. `JadwalPeminjaman.ajukan` hanya menghitung laptop berstatus DISETUJUI dan DIPINJAM untuk kuota. 
- Tes yang membuktikan: di `core/src/test/java/id/ac/upb/asetpinjam/mahasiswa/JadwalKeputusanTest`

## A-04: aturan atribut di AsetFactory 
- Pertanyaan:  Apa yang terjadi jika atribut yang diberikan ke AsetFactory.buat jumlahnya salah, angkanya tidak valid, atau kapasitas ruang nol atau negatif?
- Keputusan: Ditolak dengan IllegalArgumentException. Ruang butuh 1 atribut, laptop 2, alat lab 2. Kapasitas ruang harus angka bulat lebih dari nol.
- Alasan: Atribut lebih atau angka aneh biasanya tanda salah input. Lebih aman ditolak sejak awal.
- Dampak ke kode: AsetFactory.buat, method cekJumlah, dan Integer.parseInt yang dibungkus jadi IllegalArgumentException.
- Tes yang membuktikan: FactoryDendaTest.ruang_atributKelebihan_ditolak dan FactoryDendaTest.ruang_kapasitasNolAtauNegatif_ditolak