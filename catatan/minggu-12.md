# Catatan Minggu 12: REST API Dasar dengan Spring Boot


## Yang saya kerjakan
Minggu ini saya mengimplementasi REST API. Saya menambahkan fitur aset, menampilkan seluruh aset, mencari aset berdasarkan kode, dan menghapus aset. 

## Keputusan desain
Keputusan yang saya pakai yaitu memisahkan tanggung jawab controller dan service dengan controller hanya menangani http dan service hanya memproses pengelolaan aset.

## Kendala
Kendala yang saya alami yaitu exception asettidakditemukanexception belum dipetakan menjadi respons https 404 jadi pengujian api error. lalu kendala lainnya yaitu saat menjalankan mvn -pl api spring-boot: run.

## Penggunaan AI
- Alat yang dipakai: Chatgpt dan Claude
- Bagian yang dibantu AI: asetcontroller, asetservice, dan globalexceptionhandler.
- Prompt utama: apa saja langkah langkah yang harus dilakukan?, apakah asetcontroller dan asetservice sudah sesuai ketentuan?, kenapa pengujian test masi error?
- Yang saya ubah atau tolak dari saran AI, dan alasannya: saya menyesuaikan implementasi globalexceptionhandler dengan ketentuan struktur yang ada.
- Satu hal yang saya pahami lebih baik sekarang: saya lebih tau bahwa controller bertugas untuk menerima permintaan https, service menangani proses bisnis, dan globalexceptionhandler menangai exception biar menghasilkan respon http yang sesuai.
