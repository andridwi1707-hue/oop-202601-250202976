package id.ac.upb.asetpinjam.api.aset;

import java.util.List;
import org.springframework.stereotype.Service;

import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.Aset;
import java.util.stream.Collectors;
import id.ac.upb.asetpinjam.api.aset.AsetTidakDitemukanException;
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
       Aset aset;
    if (repository.cariByKode(permintaan.kode()).isPresent()) {
        throw new AsetSudahAdaException(permintaan.kode());
    }

    switch (permintaan.jenis()) {

        case RUANG ->
            aset = AsetFactory.buat(
                    permintaan.jenis(),
                    permintaan.kode(),
                    permintaan.nama(),
                    String.valueOf(permintaan.kapasitas()));

        case LAPTOP ->
            aset = AsetFactory.buat(
                    permintaan.jenis(),
                    permintaan.kode(),
                    permintaan.nama(),
                    permintaan.spesifikasi(),
                    permintaan.nomorInventaris());

        case ALAT_LAB ->
            aset = AsetFactory.buat(
                    permintaan.jenis(),
                    permintaan.kode(),
                    permintaan.nama(),
                    permintaan.laboratorium(),
                    permintaan.tingkatRisiko());

        default ->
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
            .collect(Collectors.toList());
    }

    /** TODO minggu 12: tidak ketemu melempar AsetTidakDitemukanException. */
    public void hapus(String kode) {
      
    if (!repository.hapus(kode)) {
        throw new AsetTidakDitemukanException(kode);
    }

    }
}
