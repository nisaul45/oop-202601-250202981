# Laporan Singkat minggu 10 : Design Pattern dan Testing

1. **Tujuan dan ruang lingkup**:
    Minggu ini (10) saya membuat dua pola desain. Pertama yaitu pola Factory (AsetFactory), yaitu satu tempat untuk membuat aset Ruang, Laptop, dan Alat Lab. Lalu, yang kedua yaitu pola Strategy (LayananDenda), yaitu aturan denda yang bisa diganti-ganti. Selanjutnya, saya juga membuat test sendiri.
    
2. **Desain**:
    Untuk AsetFactory.buat  menerima jenis aset dan daftar atribut, lalu mengembalikan objek yang sesuai. Semua pengecekan input (jumlah atribut, angka, jenis null) ada di satu tempat. Terus untuk LayananDenda menerima AturanDenda lewat konstruktor dan hanya meneruskan perhitungan ke aturan itu. Jadi aturan denda bisa diganti (flat atau progresif) tanpa mengubah LayananDenda.

3. **Hasil**: 

    ![hasil pengujian](screenshot/hasiltestminggu10.png)

    Tautan commit: https://github.com/nisaul45/oop-202601-250202981/commit/582c946ee5ce72c03c9b54b993ae3a0d5d9c1315

4. **Keputusan dan asumsi**: 
    Keputusan yang saya pakai sudah ada di `docs/asumsi.md`.
    A-04: AsetFactory menolak data yang salah dengan IllegalArgumentException. 

5. **Kendala dan solusi**: 
    Tes `ruang_kapasitasNolAtauNegatif_ditolak` gagal atau error karena `Ruang` belum menolak kapasitas nol. Solusi saya tambahkan validasi kapasitas lebih dari nol di konstruktor `Ruang`.

6. **Refleksi**: 
    Kalau ngulang, sya ingin menulis tesnya lebih dulu sebelum menulis kodenya. 
