package id.ac.upb.asetpinjam.factory;

import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

/** Minggu 10: pola Factory. Satu pintu untuk membuat aset dari jenisnya. */
public final class AsetFactory {

    private AsetFactory() {
    }

    /**
     * TODO minggu 10: buat aset sesuai jenis. Urutan atribut:
     * RUANG    : [kapasitas]
     * LAPTOP   : [spesifikasi, nomorInventaris]
     * ALAT_LAB : [laboratorium, tingkatRisiko (nama enum TingkatRisiko)]
     * Jumlah atribut salah, angka tidak valid, atau jenis null: IllegalArgumentException.
     */
    public static Aset buat(JenisAset jenis, String kode, String nama, String... atribut) {
        if (jenis == null) {
            throw new IllegalArgumentException("jenis tidak boleh null");
        }
        if (atribut == null) {
        throw new IllegalArgumentException("atribut tidak boleh null");
        }
        try {
            switch (jenis) {
                case RUANG:
                    cekJumlah(atribut, 1);
                    return new Ruang(kode, nama, Integer.parseInt(atribut[0]));
                case LAPTOP:
                    cekJumlah(atribut, 2);
                    return new Laptop(kode, nama, atribut[0], atribut[1]);
                case ALAT_LAB:
                    cekJumlah(atribut, 2);
                    return new AlatLab(kode, nama, atribut[0],
                            TingkatRisiko.valueOf(atribut[1]));
                default:
                    throw new IllegalArgumentException("jenis tidak dikenal");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("angka tidak valid", e);
        }
    }

    private static void cekJumlah(String[] atribut, int diharapkan) {
        if (atribut.length != diharapkan) {
            throw new IllegalArgumentException(
                "butuh " + diharapkan + " atribut, diberi " + atribut.length);
        }
    }
}
