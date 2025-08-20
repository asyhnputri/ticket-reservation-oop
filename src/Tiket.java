import java.util.Map;
import java.util.HashMap;

class Tiket extends TicketManager {
    private final Map<String, String> benefitTiket = new HashMap<>();

    public Tiket() {
        stokTiket.put("VIP", 50);
        stokTiket.put("Diamond", 50);
        stokTiket.put("Platinum", 70);
        stokTiket.put("Gold", 70);
        stokTiket.put("Silver", 80);

        hargaTiket.put("VIP", 5000000);
        hargaTiket.put("Diamond", 4000000);
        hargaTiket.put("Platinum", 3000000);
        hargaTiket.put("Gold", 2000000);
        hargaTiket.put("Silver", 1300000);

        benefitTiket.put("VIP", "Include Hotel, Meet and Greet, Tanda Tangan Member");
        benefitTiket.put("Diamond", "Meet and Greet, Merchandise");
        benefitTiket.put("Platinum", "Merchandise, Foto Bareng");
        benefitTiket.put("Gold", "Merchandise");
        benefitTiket.put("Silver", "Akses Konser");
    }

    @Override
    public void tampilkanKategori() {
        System.out.println("=== Kategori Tiket ===");
        for (String kategori : stokTiket.keySet()) {
            System.out.println(kategori + " - Rp " + hargaTiket.get(kategori) +
                    " (Benefit: " + benefitTiket.get(kategori) + ")" +
                    " | Tersisa: " + stokTiket.get(kategori));
        }
    }
}