import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HeroDAO {
    
    // =========================================================================
    // [CREATE] Method untuk MENYIMPAN (Insert) objek Hero ke DB
    // =========================================================================
    public void simpanPahlawan(Hero h) {
        String sql = "INSERT INTO hero (nama, level) VALUES (?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
             
            pst.setString(1, h.getNama()); 
            pst.setInt(2, h.getLevel());   
            
            pst.executeUpdate();
            System.out.println("SUKSES: Hero " + h.getNama() + " berhasil masuk DB!");
            
        } catch (SQLException e) {
            System.out.println("GAGAL: Terjadi Error SQL - " + e.getMessage());
        }
    }

    // =========================================================================
    // [READ] Method untuk MEMBACA (Select) semua isi tabel
    // =========================================================================
    public List<Hero> ambilSemuaHero() {
        List<Hero> daftarHero = new ArrayList<>();
        String sql = "SELECT * FROM hero"; 

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Hero h = new Hero();
                h.setId(rs.getInt("id"));       
                h.setNama(rs.getString("nama"));  
                h.setLevel(rs.getInt("level"));
                
                daftarHero.add(h); 
            }
        } catch (SQLException e) {
            System.out.println("Error pas narik data: " + e.getMessage());
        }
        return daftarHero; 
    }

    // =========================================================================
    // [UPDATE] TUGAS: Method untuk mengedit level hero berdasarkan ID target
    // =========================================================================
    public void updateLevel(int id_target, int level_baru) {
        String sql = "UPDATE hero SET level = ? WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            
            // // SYARAT MUTLAK: Penjelasan isi tanda tanya (?) pada PreparedStatement
            pst.setInt(1, level_baru); // Tanda tanya ke-1 (?) disi dengan variabel level_baru
            pst.setInt(2, id_target);  // Tanda tanya ke-2 (?) diisi dengan variabel id_target untuk klausa WHERE
            
            int barisTerubah = pst.executeUpdate();
            if (barisTerubah > 0) {
                System.out.println("SUKSES UPDATE: Hero dengan ID " + id_target + " sekarang naik ke level " + level_baru + "!");
            } else {
                System.out.println("PERINGATAN: Hero dengan ID " + id_target + " tidak ditemukan di DB.");
            }
            
        } catch (SQLException e) {
            System.out.println("GAGAL UPDATE: Terjadi Error SQL - " + e.getMessage());
        }
    }

    // =========================================================================
    // [DELETE] TUGAS: Method untuk memecat/menghapus hero dari database
    // =========================================================================
    public void hapusHero(int id_target) {
        String sql = "DELETE FROM hero WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            
            // // SYARAT MUTLAK: Penjelasan isi tanda tanya (?) pada PreparedStatement
            pst.setInt(1, id_target); // Tanda tanya ke-1 (?) diisi dengan id_target hero yang ingin dihapus
            
            int barisTerhapus = pst.executeUpdate();
            if (barisTerhapus > 0) {
                System.out.println("SUKSES DELETE: Hero dengan ID " + id_target + " telah berhasil dihapus dari database!");
            } else {
                System.out.println("PERINGATAN: Hero dengan ID " + id_target + " gagal dihapus karena tidak ditemukan.");
            }
            
        } catch (SQLException e) {
            System.out.println("GAGAL DELETE: Terjadi Error SQL - " + e.getMessage());
        }
    }
}