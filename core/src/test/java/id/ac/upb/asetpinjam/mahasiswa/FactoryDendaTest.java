package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("week10")
class FactoryDendaTest {

    @Test
    void ruang_kodeDanNamaTersimpan() {
        Aset a = AsetFactory.buat(JenisAset.RUANG, "R-9", "Aula Utama", "120");
        assertThat(a.getKode()).isEqualTo("R-9");
        assertThat(a.getNama()).isEqualTo("Aula Utama");
        assertThat(((Ruang) a).getKapasitas()).isEqualTo(120);
    }

    @Test
    void ruang_jenisSesuai() {
        assertThat(AsetFactory.buat(JenisAset.RUANG, "R-1", "A", "10").getJenis())
                .isEqualTo(JenisAset.RUANG);
    }

    @Test
    void laptop_spesifikasiTersimpan() {
        Aset a = AsetFactory.buat(JenisAset.LAPTOP, "L-1", "Laptop", "i5/16GB", "INV-1");
        assertThat(a).isInstanceOf(Laptop.class);
        assertThat(a.getJenis()).isEqualTo(JenisAset.LAPTOP);
    }

    @Test
    void alatLab_tingkatRisikoSesuai() {
        Aset a = AsetFactory.buat(JenisAset.ALAT_LAB, "T-1", "Mikroskop", "Lab Bio", "RENDAH");
        assertThat(((AlatLab) a).getTingkatRisiko()).isEqualTo(TingkatRisiko.RENDAH);
    }

    @Test
    void ruang_atributKelebihan_ditolak() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "A", "10", "20"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ruang_kapasitasNolAtauNegatif_ditolak() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "A", "0"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "A", "-5"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void layananDenda_gantiStrategi_hasilBerbeda() {
        Aset a = AsetFactory.buat(JenisAset.RUANG, "R-1", "A", "10");
        LayananDenda tetap = new LayananDenda((aset, hari) -> 1000L);
        LayananDenda perHari = new LayananDenda((aset, hari) -> hari * 500L);
        assertThat(tetap.hitung(a, 4)).isEqualTo(1000L);
        assertThat(perHari.hitung(a, 4)).isEqualTo(2000L);
    }

    @Test
    void layananDenda_meneruskanAsetDanHariKeStrategi() {
        Aset a = AsetFactory.buat(JenisAset.RUANG, "R-7", "A", "10");
        LayananDenda l = new LayananDenda((aset, hari) -> aset.getKode().length() * 100L + hari);
        assertThat(l.hitung(a, 3)).isEqualTo(303L);
    }
}