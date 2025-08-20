import java.util.ArrayList;
import java.util.List;

class PemesananManager extends TransactionManager {
    private final List<Pemesanan> pesananList = new ArrayList<>();

    public boolean bookingTiket(String username, String kategori, int jumlah, TicketManager tiketManager) {
        if (jumlah > 2) {
            System.out.println("Hanya bisa membeli maksimal 2 tiket!");
            return false;
        }

        if (!tiketManager.cekStok(kategori, jumlah)) {
            System.out.println("Stok tiket tidak mencukupi!");
            return false;
        }

        tiketManager.kurangiStok(kategori, jumlah);
        Pemesanan pesanan = new Pemesanan(username, kategori, jumlah, false);
        pesananList.add(pesanan);
        System.out.println("Pesanan berhasil dibuat. Nomor Pesanan: " + pesanan.getId());
        return true;
    }

    public List<Pemesanan> getPesananBelumLunas(String username) {
        List<Pemesanan> belumLunas = new ArrayList<>();
        for (Pemesanan pesanan : pesananList) {
            if (pesanan.getUsername().equals(username) && !pesanan.isLunas()) {
                belumLunas.add(pesanan);
            }
        }
        return belumLunas;
    }

    public void tampilkanPesanan(String username) {
        System.out.println("=== Daftar Pesanan ===");
        boolean adaPesanan = false;
        for (Pemesanan pesanan : pesananList) {
            if (pesanan.getUsername().equals(username)) {
                System.out.println(pesanan);
                adaPesanan = true;
            }
        }
        if (!adaPesanan) {
            System.out.println("Tidak ada pesanan untuk pengguna ini.");
        }
    }
    
    

    @Override
    public void tampilkanHistori(String username) {
        System.out.println("=== Histori Pembelian ===");
        boolean adaHistori = false;
        for (Pemesanan pesanan : pesananList) {
            if (pesanan.getUsername().equals(username) && pesanan.isLunas()) {
                adaHistori = true;
                System.out.println(pesanan);
            }
        }
        if (!adaHistori) {
            System.out.println("Belum ada histori pembelian.");
        }
    }
}