import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        // Instansiasi object DAO
        HeroDAO databaseKu = new HeroDAO();

        // ---------------------------------------------------------------------
        // CEK DATA AWAL (Sebelum eksekusi Update & Delete)
        // ---------------------------------------------------------------------
        System.out.println("=== KONDISI DATABASE AWAL ===");
        List<Hero> dataAwal = databaseKu.ambilSemuaHero();
        for (Hero h : dataAwal) {
            System.out.println("ID: " + h.getId() + " | Nama: " + h.getNama() + " | Level: " + h.getLevel());
        }
        System.out.println("--------------------------------------------------\n");

        // ---------------------------------------------------------------------
        // SKENARIO 1: UPDATE DATA
        // Mengubah Level Hero dengan ID 1 menjadi level 100
        // ---------------------------------------------------------------------
        System.out.println("=== MENGEKSEKUSI OPERASI UPDATE ===");
        databaseKu.updateLevel(1, 100);
        System.out.println("--------------------------------------------------\n");

        // ---------------------------------------------------------------------
        // SKENARIO 2: DELETE DATA
        // Menghapus Hero dengan ID 2 dari database
        // ---------------------------------------------------------------------
        System.out.println("=== MENGEKSEKUSI OPERASI DELETE ===");
        databaseKu.hapusHero(2);
        System.out.println("--------------------------------------------------\n");

        // ---------------------------------------------------------------------
        // CEK DATA AKHIR (Membuktikan perubahan secara realtime)
        // ---------------------------------------------------------------------
        System.out.println("=== KONDISI DATABASE TERBARU (READ ULANG) ===");
        List<Hero> dataTerbaru = databaseKu.ambilSemuaHero();
        if (dataTerbaru.isEmpty()) {
            System.out.println("Database kosong atau tidak ada data hero.");
        } else {
            for (Hero h : dataTerbaru) {
                System.out.println("ID: " + h.getId() + " | Nama: " + h.getNama() + " | Level: " + h.getLevel());
            }
        }
        System.out.println("=============================================");
    }
}