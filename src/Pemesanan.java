import java.util.UUID;

public class Pemesanan {
    private final String id;
    private final String username;
    private final String kategori;
    private final int jumlah;
    private boolean lunas;

    public Pemesanan(String username, String kategori, int jumlah, boolean lunas) {
        this.id = UUID.randomUUID().toString();
        this.username = username;
        this.kategori = kategori;
        this.jumlah = jumlah;
        this.lunas = lunas;
    }

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getKategori() {
        return kategori;
    }

    public int getJumlah() {
        return jumlah;
    }

    public boolean isLunas() {
        return lunas;
    }

    public void setLunas(boolean lunas) {
        this.lunas = lunas;
    }

    @Override
    public String toString() {
        return "Pemesanan = ID: " + id + "\n" +
               "Kategori = " + kategori + "\n" +
               "Jumlah = " + jumlah + "\n" +
               "Lunas = " + (lunas ? "Pesanan lunas" : "Belum lunas");
    }
}