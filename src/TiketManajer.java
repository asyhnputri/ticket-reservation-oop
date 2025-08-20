import java.util.Map;
import java.util.HashMap;

abstract class TicketManager {
    protected Map<String, Integer> stokTiket = new HashMap<>();
    protected Map<String, Integer> hargaTiket = new HashMap<>();

    public abstract void tampilkanKategori();

    public Map<String, Integer> getStokTiket() {
        return stokTiket;
    }
    
    public boolean cekStok(String kategori, int jumlah) {
        return stokTiket.getOrDefault(kategori, 0) >= jumlah;
    }

    public void kurangiStok(String kategori, int jumlah) {
        stokTiket.put(kategori, stokTiket.get(kategori) - jumlah);
    }

    public void kembalikanStok(String kategori, int jumlah) {
        stokTiket.put(kategori, stokTiket.getOrDefault(kategori, 0) + jumlah);
    }
    
    public int getHarga(String kategori) {
        return hargaTiket.getOrDefault(kategori, 0);
    }    
}