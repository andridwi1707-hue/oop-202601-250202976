package id.ac.upb.asetpinjam.mahasiswa;

import static id.ac.upb.asetpinjam.TestSupport.laptop;
import static id.ac.upb.asetpinjam.TestSupport.peminjam;
import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static id.ac.upb.asetpinjam.TestSupport.ruang;
import static org.assertj.core.api.Assertions.assertThat;

import id.ac.upb.asetpinjam.config.Varian;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjaman;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class TesTambahanMinggu10 {
      @Test
    void hapusMengembalikanFalseJikaIdTidakAda() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);

        assertThat(jadwal.hapus("X")).isFalse();
    }

    @Test
    void hapusMengembalikanTrueJikaIdAda() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);

        jadwal.tambah(pinjam("1", peminjam("P1"), ruang("R1"), 8, 9));

        assertThat(jadwal.hapus("1")).isTrue();
    }

    @Test
    void semuaUrutMulaiMengurutkanData() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);

        jadwal.tambah(pinjam("2", peminjam("P1"), ruang("R1"), 10, 11));
        jadwal.tambah(pinjam("1", peminjam("P1"), ruang("R1"), 8, 9));

        List<Peminjaman> hasil = jadwal.semuaUrutMulai();

        assertThat(hasil.get(0).getId()).isEqualTo("1");
    }

    @Test
    void perAsetMenghasilkanDuaKelompok() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);

        jadwal.tambah(pinjam("1", peminjam("P1"), ruang("R1"), 8, 9));
        jadwal.tambah(pinjam("2", peminjam("P2"), ruang("R2"), 8, 9));

        Map<String, List<Peminjaman>> hasil = jadwal.perAset();

        assertThat(hasil).hasSize(2);
    }

    @Test
    void bentrokJikaWaktuBeririsan() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);

        jadwal.tambah(pinjam("1", peminjam("P1"), ruang("R1"), 8, 10));

        Peminjaman baru = pinjam("2", peminjam("P2"), ruang("R1"), 9, 11);

        assertThat(jadwal.bentrok(baru)).isTrue();
    }

    @Test
    void tidakBentrokJikaAsetBerbeda() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);

        jadwal.tambah(pinjam("1", peminjam("P1"), ruang("R1"), 8, 10));

        Peminjaman baru = pinjam("2", peminjam("P2"), ruang("R2"), 9, 11);

        assertThat(jadwal.bentrok(baru)).isFalse();
    }

    @Test
    void perAsetUntukSatuKodeBerisiDuaData() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);

        jadwal.tambah(pinjam("1", peminjam("P1"), ruang("R1"), 8, 9));
        jadwal.tambah(pinjam("2", peminjam("P2"), ruang("R1"), 10, 11));

        assertThat(jadwal.perAset().get("R1")).hasSize(2);
    }

    @Test
    void tambahMenambahJumlahData() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);

        jadwal.tambah(pinjam("1", peminjam("P1"), laptop("L1"), 8, 9));

        assertThat(jadwal.semuaUrutMulai()).hasSize(1);
    }
}
