package id.ac.upb.asetpinjam.mahasiswa;

import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import id.ac.upb.asetpinjam.TestSupport;
import id.ac.upb.asetpinjam.exception.KuotaHabisException;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("week9")
class JadwalKeputusanTest {

    private JadwalPeminjaman jadwal;

    @BeforeEach
    void siapkan() {
        jadwal = new JadwalPeminjaman(1);
    }

    private Peminjaman buat(String id, Peminjam p, Aset aset, StatusPeminjaman status) {
        Peminjaman x = pinjam(id, p, aset, 9, 11);
        x.setStatusDariPenyimpanan(status);
        return x;
    }

    // --- Keputusan 1: DITOLAK / DIBATALKAN tidak menempati jadwal ---

    @Test
    void ajukanDiAtasPeminjamanDitolak_tidakBentrok() {
        Aset r = TestSupport.ruang("R-1");
        jadwal.tambah(buat("1", TestSupport.peminjam("P1"), r, StatusPeminjaman.DITOLAK));

        jadwal.ajukan(buat("2", TestSupport.peminjam("P2"), r, StatusPeminjaman.DIAJUKAN));

        assertThat(jadwal.semuaUrutMulai()).hasSize(2);
    }

    @Test
    void ajukanDiAtasPeminjamanDibatalkan_tidakBentrok() {
        Aset r = TestSupport.ruang("R-1");
        jadwal.tambah(buat("1", TestSupport.peminjam("P1"), r, StatusPeminjaman.DIBATALKAN));

        jadwal.ajukan(buat("2", TestSupport.peminjam("P2"), r, StatusPeminjaman.DIAJUKAN));

        assertThat(jadwal.semuaUrutMulai()).hasSize(2);
    }

    @Test
    void peminjamanDisetujui_tetapMenempatiJadwal() {
        Aset r = TestSupport.ruang("R-1");
        jadwal.tambah(buat("1", TestSupport.peminjam("P1"), r, StatusPeminjaman.DISETUJUI));

        assertThat(jadwal.bentrok(buat("2", TestSupport.peminjam("P2"), r, StatusPeminjaman.DIAJUKAN)))
                .isTrue();
    }

    // --- Keputusan 2: DIAJUKAN tidak dihitung kuota ---

    @Test
    void pengajuanDiajukan_tidakMenghabiskanKuota() {
        Peminjam p = TestSupport.peminjam("P1");
        jadwal.tambah(buat("1", p, TestSupport.laptop("L-1"), StatusPeminjaman.DIAJUKAN));

        jadwal.ajukan(buat("2", p, TestSupport.laptop("L-2"), StatusPeminjaman.DIAJUKAN));

        assertThat(jadwal.semuaUrutMulai()).hasSize(2);
    }

    @Test
    void laptopDisetujui_menghabiskanKuota() {
        Peminjam p = TestSupport.peminjam("P1");
        jadwal.tambah(buat("1", p, TestSupport.laptop("L-1"), StatusPeminjaman.DISETUJUI));

        assertThatThrownBy(() -> jadwal.ajukan(buat("2", p, TestSupport.laptop("L-2"), StatusPeminjaman.DIAJUKAN)))
                .isInstanceOf(KuotaHabisException.class)
                .hasMessageContaining(p.id());
        assertThat(jadwal.semuaUrutMulai()).hasSize(1); // jadwal tidak berubah
    }
}