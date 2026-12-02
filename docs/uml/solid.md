## 1. OCP (Open/Closed Principle)
Kelas: `AturanDenda`, `DendaFlat`, `DendaProgresif`.
Aturan denda baru bisa dibuat dengan bikin kelas baru yang implementnya `AturanDenda`, jadi tidak perlu mengubah `DendaFlat`, `DendaProgresif`.

## 2. SRP (Single Responsibility Principle)
Kelas: `Peminjaman`, `JadwalPeminjaman`, `KatalogAset`.
`Peminjaman` hanya menyimpan data pengajuan, `JadwalPeminjaman` mengurus jadwal dan bentrok,
`KatalogAset` mengurus daftar dan pencarian aset. Perubahan di satu kelas tidak memengaruhi yang lain.