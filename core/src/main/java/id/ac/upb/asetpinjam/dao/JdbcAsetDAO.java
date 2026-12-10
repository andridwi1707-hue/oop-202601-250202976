package id.ac.upb.asetpinjam.dao;

import id.ac.upb.asetpinjam.model.Aset;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import id.ac.upb.asetpinjam.exception.DataAksesException;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import java.sql.ResultSet;
import java.sql.Types;

/**
 * Minggu 11: implementasi JDBC. WAJIB PreparedStatement (tidak boleh menggabung string SQL dengan input),
 * try-with-resources, dan SQLException dibungkus DataAksesException.
 * Pembuatan objek dari baris database gunakan AsetFactory (minggu 10).
 */
public class JdbcAsetDAO implements AsetDAO {

    private final Supplier<Connection> sumberKoneksi;

    public JdbcAsetDAO(Supplier<Connection> sumberKoneksi) {
        this.sumberKoneksi = sumberKoneksi;
    }

    @Override
    public void simpan(Aset aset) {
       String sql = """
        INSERT INTO aset
        (kode, nama, jenis, status, kondisi,
         kapasitas, spesifikasi, nomor_inventaris,
         laboratorium, tingkat_risiko)
        VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

    try (Connection c = sumberKoneksi.get();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setString(1, aset.getKode());
        ps.setString(2, aset.getNama());
        ps.setString(3, aset.getJenis().name());
        ps.setString(4, aset.getStatus().name());
        ps.setString(5, aset.getKondisi().name());

        if (aset instanceof Ruang r) {
            ps.setInt(6, r.getKapasitas());
            ps.setString(7, null);
            ps.setString(8, null);
            ps.setString(9, null);
            ps.setString(10, null);

        } else if (aset instanceof Laptop l) {
            ps.setNull(6, java.sql.Types.INTEGER);
            ps.setString(7, l.getSpesifikasi());
            ps.setString(8, l.getNomorInventaris());
            ps.setString(9, null);
            ps.setString(10, null);

        } else if (aset instanceof AlatLab a) {
            ps.setNull(6, java.sql.Types.INTEGER);
            ps.setString(7, null);
            ps.setString(8, null);
            ps.setString(9, a.getLaboratorium());
            ps.setString(10, a.getTingkatRisiko().name());
        }

        ps.executeUpdate();

    } catch (SQLException e) {
        throw new DataAksesException("Gagal menyimpan aset", e);
    }
    }

    @Override
    public Optional<Aset> cariByKode(String kode) {
        String sql = "SELECT * FROM aset WHERE kode = ?";

    try (Connection c = sumberKoneksi.get();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setString(1, kode);

        try (ResultSet rs = ps.executeQuery()) {

            if (!rs.next()) {
                return Optional.empty();
            }

            Aset aset = AsetFactory.buat(
                    JenisAset.valueOf(rs.getString("jenis")),
                    rs.getString("kode"),
                    rs.getString("nama"),
                    switch (JenisAset.valueOf(rs.getString("jenis"))) {
                        case RUANG -> new String[]{
                                String.valueOf(rs.getInt("kapasitas"))
                        };
                        case LAPTOP -> new String[]{
                                rs.getString("spesifikasi"),
                                rs.getString("nomor_inventaris")
                        };
                        case ALAT_LAB -> new String[]{
                                rs.getString("laboratorium"),
                                rs.getString("tingkat_risiko")
                        };
                    });

            aset.setStatus(
                    id.ac.upb.asetpinjam.model.StatusAset.valueOf(
                            rs.getString("status")));

            aset.setKondisi(
                    id.ac.upb.asetpinjam.model.Kondisi.valueOf(
                            rs.getString("kondisi")));

            return Optional.of(aset);
        }

    } catch (SQLException e) {
        throw new DataAksesException("Gagal mencari aset", e);
    }
    }

    @Override
    public List<Aset> semua() {
        List<Aset> hasil = new java.util.ArrayList<>();

    String sql = "SELECT * FROM aset";

    try (Connection c = sumberKoneksi.get();
         PreparedStatement ps = c.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            JenisAset jenis = JenisAset.valueOf(rs.getString("jenis"));

            Aset aset = AsetFactory.buat(
                    jenis,
                    rs.getString("kode"),
                    rs.getString("nama"),
                    switch (jenis) {
                        case RUANG -> new String[]{
                                String.valueOf(rs.getInt("kapasitas"))
                        };
                        case LAPTOP -> new String[]{
                                rs.getString("spesifikasi"),
                                rs.getString("nomor_inventaris")
                        };
                        case ALAT_LAB -> new String[]{
                                rs.getString("laboratorium"),
                                rs.getString("tingkat_risiko")
                        };
                    });

            aset.setStatus(
                    id.ac.upb.asetpinjam.model.StatusAset.valueOf(
                            rs.getString("status")));

            aset.setKondisi(
                    id.ac.upb.asetpinjam.model.Kondisi.valueOf(
                            rs.getString("kondisi")));

            hasil.add(aset);
        }

        return hasil;

    } catch (SQLException e) {
        throw new DataAksesException("Gagal mengambil semua aset", e);
    }
    }

    @Override
    public void perbarui(Aset aset) {
       String sql = """
        UPDATE aset
        SET nama = ?,
            jenis = ?,
            status = ?,
            kondisi = ?,
            kapasitas = ?,
            spesifikasi = ?,
            nomor_inventaris = ?,
            laboratorium = ?,
            tingkat_risiko = ?
        WHERE kode = ?
        """;

    try (Connection c = sumberKoneksi.get();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setString(1, aset.getNama());
        ps.setString(2, aset.getJenis().name());
        ps.setString(3, aset.getStatus().name());
        ps.setString(4, aset.getKondisi().name());

        if (aset instanceof Ruang ruang) {
            ps.setInt(5, ruang.getKapasitas());
        } else {
            ps.setNull(5, Types.INTEGER);
        }

        if (aset instanceof Laptop laptop) {
            ps.setString(6, laptop.getSpesifikasi());
            ps.setString(7, laptop.getNomorInventaris());
        } else {
            ps.setNull(6, Types.VARCHAR);
            ps.setNull(7, Types.VARCHAR);
        }

        if (aset instanceof AlatLab alat) {
            ps.setString(8, alat.getLaboratorium());
            ps.setString(9, alat.getTingkatRisiko().name());
        } else {
            ps.setNull(8, Types.VARCHAR);
            ps.setNull(9, Types.VARCHAR);
        }

        ps.setString(10, aset.getKode());

        ps.executeUpdate();

    } catch (SQLException e) {
        throw new DataAksesException("Gagal memperbarui aset", e);
    }
    }

    @Override
    public boolean hapus(String kode) {
       
    String sql = "DELETE FROM aset WHERE kode = ?";

    try (Connection c = sumberKoneksi.get();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setString(1, kode);

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        throw new DataAksesException("Gagal menghapus aset", e);
    }
    }
}
