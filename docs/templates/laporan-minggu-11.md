# Laporan Singkat minggu 11: Persistensi Data: DAO dan JDBC

1. **Tujuan dan ruang lingkup** 
   
    Pada minggu 11 tujuan pengerjaannya adalah membuat aplikasi aset pinjam yang dapat menyimpan dan mengambil data menggunakan database PostgreSQL. Yang saya membuat ada dua kelas DAO, yaitu JdbcAsetDAO dan JdbcPeminjamanDAO.

    JdbcAsetDAO digunakan untuk menyimpan, mencari, menampilkan, memperbarui, dan menghapus data aset. Sementara itu, JdbcPeminjamanDAO digunakan untuk menyimpan, mencari, dan memperbarui status peminjaman.

2. **Desain**
   
    Saya menggunakan JDBC sebagai penghubung antara program java dengan database postgresql. Ada beberapa kelas yang digunakan anatara lainnya yaitu ada koneksi, JdbcasetDAO, JbdcPeminjamanDAO, AsetFactory, dan DataAksesException. Lalu saya juga menggunakan satu tabel aset buat simpan tiga jenis aset.

3. **Hasil**
![hasil](screenshot/hasiltesminggu11.png)
Tautan commit: https://github.com/nisaul45/oop-202601-250202981/commit/01781834f0ba6a7600ef18078a764b1a539cb6a0

4. **Keputusan dan asumsi**
    
    Menggunakan satu tabel `aset` untuk menyimpan Ruang, Laptop, dan Alat Lab. Lalu, pada `AsetFactory` digunakan untuk membuat kembali objek aset dari data database.

5. **Kendala dan solusi**
    
    Saya mengalami beberapa kendala yaitu Docker Engine awalnya tidak dapat diakses Solusinya adalah membuka Docker Desktop dan memastikan Engine sudah berjalan. Tes DAO masih dilewati karena konfigurasi DB_URL belum terbaca oleh proses pengujian. Solusinya adalah mengatur variabel lingkungan melalui PowerShell dan menjalankan ulang tes setelah database aktif.

6. **Refleksi**: 
    
    Kalau bisa mengulang pengerjaan ini, saya akan menyiapkan database dan menguji koneksinya terlebih dahulu sebelum membuat seluruh fungsi DAO agar kesalahan lebih mudah ditemukan.
