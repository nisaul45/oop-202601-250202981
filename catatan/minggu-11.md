# Catatan Minggu 11: Persistensi Data: DAO dan JDBC

## Yang saya kerjakan
Minggu ini saya mengerjakan penyimpanan data aplikasi aset pinjam. Saya membuat dua kelas DAO, yaitu ada JdbcAsetDAO dan JdbcPeminjamanDAO. 

## Keputusan desain
Saya menggunakan satu tabel aset untuk menyimpan semua jenis aset, yaitu Ruang, Laptop, dan Alat Lab. Lalu untuk data peminjaman, saya menggunakan tabel peminjaman yang terhubung dengan tabel peminjam dan aset melalui foreign key.

## Kendala
Kendala saya yaitu Docker Engine belum aktif sehingga database belum bisa dijalankan. Saya mengatasinya dengan membuka Docker Desktop terlebih dahulu. Kendala lainnya yaitu pengaturan variabel lingkungan seperti `DB_URL`, `DB_USER`, dan `DB_PASSWORD`. Saya perlu memahami bahwa file `.env` digunakan oleh Docker Compose.

## Penggunaan AI
- Alat yang dipakai: Calude
- Bagian yang dibantu AI: Penyusunan JdbcAsetDAO.java dan JdbcPeminjamanDAO.java.
- Prompt utama: Apa saja langkah langkah yang harus dilakukan?, apakah kode (JdbcAsetDAO.java dan JdbcPeminjamanDAO.java.) sudah sesuai?, Kenapa tes Minggu11DaoTest masih ada yang terlewati?.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya menyesuaikan konfigurasi database dengan file .env, docker-compose.yml.
- Satu hal yang saya pahami lebih baik sekarang: Saya jadi tau kalau DAO digunakan untuk memisahkan proses pengelolaan data dari bagian program lainnya.
