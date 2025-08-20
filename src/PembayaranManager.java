import java.util.List;
import java.util.Scanner;

class PembayaranManager extends TransactionManager {
    @Override
    public void tampilkanHistori(String username) {
        System.out.println("Fitur histori khusus pembayaran belum diterapkan.");
    }

    // Menampilkan daftar tagihan pengguna
    public void tampilkanTagihan(String username, PemesananManager pemesananManager, TicketManager tiketManager) {
        System.out.println("=== Daftar Tagihan Belum Lunas ===");
        List<Pemesanan> tagihanBelumLunas = pemesananManager.getPesananBelumLunas(username);
        if (tagihanBelumLunas.isEmpty()) {
            System.out.println("Tidak ada tagihan yang perlu dibayar.");
            return;
        }

        for (Pemesanan pesanan : tagihanBelumLunas) {
            int totalHarga = pesanan.getJumlah() * tiketManager.getHarga(pesanan.getKategori());
            System.out.println("Nomor Pesanan: " + pesanan.getId());
            System.out.println("Kategori: " + pesanan.getKategori());
            System.out.println("Jumlah: " + pesanan.getJumlah());
            System.out.println("Total Harga: Rp " + totalHarga);
        }
    }

    // Memproses pelunasan pesanan
    public void lunasiPesanan(String username, PemesananManager pemesananManager, TicketManager tiketManager, Scanner scanner) {
        List<Pemesanan> pesananBelumLunas = pemesananManager.getPesananBelumLunas(username);

        if (pesananBelumLunas.isEmpty()) {
            System.out.println("Tidak ada pesanan yang perlu dilunasi.");
            return;
        }

        for (Pemesanan pesanan : pesananBelumLunas) {
            int totalHarga = pesanan.getJumlah() * tiketManager.getHarga(pesanan.getKategori());
            System.out.println("\n=== Detail Pesanan ===");
            System.out.println("Nomor Pesanan: " + pesanan.getId());
            System.out.println("Kategori: " + pesanan.getKategori());
            System.out.println("Jumlah: " + pesanan.getJumlah());
            System.out.println("Total Harga: Rp " + totalHarga);
            System.out.println("Nomor Virtual Account: 123456789");
            System.out.print("Apakah ingin melunasi pesanan ini? (ya/tidak): ");

            String jawab = scanner.nextLine().trim();
            while (!jawab.equalsIgnoreCase("ya") && !jawab.equalsIgnoreCase("tidak")) {
                System.out.print("Input tidak valid. Harap masukkan 'ya' atau 'tidak': ");
                jawab = scanner.nextLine().trim();
            }

            if (jawab.equalsIgnoreCase("ya")) {
                pesanan.setLunas(true);
                System.out.println("Pembayaran berhasil untuk pesanan: " + pesanan.getId());
            } else {
                tiketManager.kembalikanStok(pesanan.getKategori(), pesanan.getJumlah());
                System.out.println("Pesanan " + pesanan.getId() + " dibatalkan. Stok tiket dikembalikan.");
            }
        }
    }
}