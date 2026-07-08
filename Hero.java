public class Hero {
    private int id;
    private String nama;
    private int level;

    // 1. Constructor Kosong (Wajib supaya HeroDAO tidak eror)
    public Hero() {
    }

    // 2. Constructor Berparameter (Wajib supaya MainApp tidak eror)
    public Hero(String nama, int level) {
        this.nama = nama;
        this.level = level;
    }

    // 3. Getter dan Setter Lengkap & Terbuka untuk HeroDAO
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }
} 