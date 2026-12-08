package id.ac.upb.asetpinjam.mahasiswa;

import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static org.assertj.core.api.Assertions.assertThat;

import id.ac.upb.asetpinjam.TestSupport;
import id.ac.upb.asetpinjam.config.Varian;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjaman;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("week7")
class BatasBentrokTest {

    private JadwalPeminjaman jadwal;

    @BeforeEach
    void siapkan() {
        jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
    }

    private Peminjaman buat(String id, String kodeRuang, int mulai, int selesai) {
        return pinjam(id, TestSupport.peminjam("P" + id), TestSupport.ruang(kodeRuang), mulai, selesai);
    }

    @Test
    void selesaiSamaDenganMulai_tidakBentrok() {
        jadwal.tambah(buat("1", "R-1", 9, 11));
        assertThat(jadwal.bentrok(buat("2", "R-1", 11, 13))).isFalse();
    }

    @Test
    void mulaiSamaDenganSelesai_arahSebaliknya_tidakBentrok() {
        jadwal.tambah(buat("1", "R-1", 11, 13));
        assertThat(jadwal.bentrok(buat("2", "R-1", 9, 11))).isFalse();
    }

    @Test
    void mulaiSamaPersis_bentrok() {
        jadwal.tambah(buat("1", "R-1", 9, 11));
        assertThat(jadwal.bentrok(buat("2", "R-1", 9, 10))).isTrue();
    }

    @Test
    void selesaiSamaPersis_bentrok() {
        jadwal.tambah(buat("1", "R-1", 9, 11));
        assertThat(jadwal.bentrok(buat("2", "R-1", 10, 11))).isTrue();
    }

    @Test
    void rentangIdentik_bentrok() {
        jadwal.tambah(buat("1", "R-1", 9, 11));
        assertThat(jadwal.bentrok(buat("2", "R-1", 9, 11))).isTrue();
    }

    @Test
    void baruTerkandungDiDalamLama_bentrok() {
        jadwal.tambah(buat("1", "R-1", 8, 14));
        assertThat(jadwal.bentrok(buat("2", "R-1", 10, 12))).isTrue();
    }

    @Test
    void baruMembungkusLama_bentrok() {
        jadwal.tambah(buat("1", "R-1", 10, 12));
        assertThat(jadwal.bentrok(buat("2", "R-1", 8, 14))).isTrue();
    }

    @Test
    void waktuSamaTapiAsetBeda_tidakBentrok() {
        jadwal.tambah(buat("1", "R-1", 9, 11));
        assertThat(jadwal.bentrok(buat("2", "R-2", 9, 11))).isFalse();
    }

    @Test
    void jadwalKosong_tidakBentrok() {
        assertThat(jadwal.bentrok(buat("1", "R-1", 9, 11))).isFalse();
    }

    @Test
    void berurutanBeruntun_semuaTidakBentrok() {
        jadwal.tambah(buat("1", "R-1", 8, 9));
        jadwal.tambah(buat("2", "R-1", 9, 10));
        assertThat(jadwal.bentrok(buat("3", "R-1", 10, 11))).isFalse();
    }
}