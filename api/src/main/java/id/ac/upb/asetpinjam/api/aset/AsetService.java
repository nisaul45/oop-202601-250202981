package id.ac.upb.asetpinjam.api.aset;

import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Minggu 12: logika aplikasi di antara controller dan repository.
 * Gunakan AsetFactory dari modul core untuk membuat objek aset (jangan membuat sendiri per jenis di sini).
 */
@Service
public class AsetService {

    private final AsetRepository repository;

    public AsetService(AsetRepository repository) {
        this.repository = repository;
    }

    /**
     * TODO minggu 12: buat aset dari permintaan lalu simpan.
     * Minggu 13: kode yang sudah ada melempar AsetSudahAdaException.
     */
    public AsetResponse buat(AsetRequest permintaan) {

        if (permintaan == null || permintaan.jenis() == null) {
            throw new IllegalArgumentException("Permintaan dan jenis aset tidak boleh null");
        }

        Aset aset;

        switch (permintaan.jenis()) {

            case RUANG:
                if (permintaan.kapasitas() == null) {
                    throw new IllegalArgumentException("Kapasitas wajib diisi untuk aset RUANG");
                }

                aset = AsetFactory.buat(
                    JenisAset.RUANG,
                    permintaan.kode(),
                    permintaan.nama(),
                    String.valueOf(permintaan.kapasitas())
                );
                break;

            case LAPTOP:
                aset = AsetFactory.buat(
                    JenisAset.LAPTOP,
                    permintaan.kode(),
                    permintaan.nama(),
                    permintaan.spesifikasi(),
                    permintaan.nomorInventaris()
                );
                break;

            case ALAT_LAB:
                if (permintaan.tingkatRisiko() == null
                        || permintaan.tingkatRisiko().isBlank()) {
                    throw new IllegalArgumentException("Tingkat risiko wajib diisi untuk aset ALAT_LAB");
                }

                aset = AsetFactory.buat(
                    JenisAset.ALAT_LAB,
                    permintaan.kode(),
                    permintaan.nama(),
                    permintaan.laboratorium(),
                    permintaan.tingkatRisiko()
                );
                break;

            default:
                throw new IllegalArgumentException("Jenis aset tidak dikenal");
        }

        repository.simpan(aset);

        return AsetResponse.dari(aset);
    }

    /** TODO minggu 12: tidak ketemu melempar AsetTidakDitemukanException. */
    public AsetResponse cari(String kode) {
        return repository.cariByKode(kode)
                .map(AsetResponse::dari)
                .orElseThrow(() -> new AsetTidakDitemukanException(kode));
    }
       

    /** TODO minggu 12. */
    public List<AsetResponse> semua() {
       return repository.semua()
                .stream()
                .map(AsetResponse::dari)
                .toList();
    }

    /** TODO minggu 12: tidak ketemu melempar AsetTidakDitemukanException. */
    public void hapus(String kode) {
        boolean berhasil = repository.hapus(kode);

        if (!berhasil) {
            throw new AsetTidakDitemukanException(kode);
        }
    }
}
