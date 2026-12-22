import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BarangDAO {

    // READ: PreparedStatement + ResultSet
    public List<Barang> getAllBarang() throws SQLException {
        List<Barang> list = new ArrayList<>();
        String sql = "SELECT id, nama_barang, harga, stok FROM barang ORDER BY id";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Barang(
                        rs.getInt("id"),
                        rs.getString("nama_barang"),
                        rs.getInt("harga"),
                        rs.getInt("stok")
                ));
            }
        }
        return list;
    }

    // CREATE: PreparedStatement + Transaction
    public void tambahBarang(Barang b) throws SQLException {
        String sql = "INSERT INTO barang (nama_barang, harga, stok) VALUES (?, ?, ?)";
        try (Connection conn = KoneksiDB.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, b.getNamaBarang());
                ps.setInt(2, b.getHarga());
                ps.setInt(3, b.getStok());
                ps.executeUpdate();
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    // UPDATE: PreparedStatement + Transaction
    public void ubahBarang(Barang b) throws SQLException {
        String sql = "UPDATE barang SET nama_barang = ?, harga = ?, stok = ? WHERE id = ?";
        try (Connection conn = KoneksiDB.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, b.getNamaBarang());
                ps.setInt(2, b.getHarga());
                ps.setInt(3, b.getStok());
                ps.setInt(4, b.getId());
                ps.executeUpdate();
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    // DELETE: PreparedStatement + Transaction
    public void hapusBarang(int id) throws SQLException {
        String sql = "DELETE FROM barang WHERE id = ?";
        try (Connection conn = KoneksiDB.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }
}
