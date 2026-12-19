# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan
Saya melengkapi atau membuat AsetFactory untuk membuat aset dari jenisnya (Ruang, Laptop, Alat Lab) dan memvalidasi atributnya. Lalu, saya juga mengisi LayananDenda supaya menerima aturan denda lewat konstruktor. Terus, saya juga membuat test FactoryDendaTest.

## Keputusan desain
Pada factory menolak data yang salah (jumlah atribut, angka bukan angka, kapasitas nol atau negatif, jenis null) dengan IllegalArgumentException. LayananDenda tidak membuat aturan sendiri, tetapi menerimanya dari luar.

## Kendala
Muncul error saat menjalankan test di Minggu10Pattern. Sempat bingung untuk menentukan atau membuat tes apa saja yang cukup untuk memenuhi syarat minimal delapan tes bikinan sendiri.

## Penggunaan AI
- Alat yang dipakai: Calude
- Bagian yang dibantu AI: `AsetFactory` dan contoh test di `FactoryDendaTest`.
- Prompt utama: Apa saja langkah langkah yang harus dilakukan?, Apakah koode `LayananDenda.java` sudah sesuai?, 
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya menyesuaikan ttes dengan implementasi dan ketentuan pengujian.
- Satu hal yang saya pahami lebih baik sekarang: Perbedaan antara factory dan trategy. Factory mengurus cara membuat objek, sedangkan strategy mengurus cara menghitung sesuatu yang bisa diganti.
