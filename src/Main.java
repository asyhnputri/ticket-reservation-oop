import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            // Inisialisasi objek dan database pengguna
            Tiket tiketManager = new Tiket();
            PemesananManager pemesananManager = new PemesananManager();
            PembayaranManager pembayaranManager = new PembayaranManager();
            Map<String, User> userDatabase = new HashMap<>();
            String currentUser = null;

            // Loop utama untuk halaman login
            while (true) {
                // Halaman Login
                while (currentUser == null) {
                    System.out.println("=== Selamat Datang ===");
                    System.out.println("1. Sign Up");
                    System.out.println("2. Login");
                    System.out.println("3. Exit");
                    System.out.print("Pilih: ");
                    int pilihan;
                    try {
                        pilihan = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Input tidak valid. Harap masukkan angka.");
                        continue;
                    }

                    if (pilihan == 1) { // Sign Up
                        System.out.print("Username: ");
                        String username = scanner.nextLine().trim();

                        System.out.print("Password: ");
                        String password = scanner.nextLine().trim();

                        System.out.print("NIK: ");
                        String nik = scanner.nextLine().trim();

                        System.out.print("Email: ");
                        String email = scanner.nextLine().trim();

                        System.out.print("Nomor Telepon: ");
                        String noTelepon = scanner.nextLine().trim();

                        // Validasi input
                        if (username.isEmpty() || password.isEmpty() || nik.isEmpty() || email.isEmpty() || noTelepon.isEmpty()) {
                            System.out.println("Registrasi gagal! Semua kolom wajib diisi.");
                            continue;
                        }

                        if (!nik.matches("\\d+")) {
                            System.out.println("NIK harus berupa angka.");
                            continue;
                        }

                        if (!noTelepon.matches("\\d+")) {
                            System.out.println("Nomor telepon harus berupa angka.");
                            continue;
                        }

                        if (!email.contains("@") || !email.contains(".")) {
                            System.out.println("Format email tidak valid.\n");
                            continue;
                        }

                        // Cek apakah username sudah terdaftar
                        if (userDatabase.containsKey(username)) {
                            System.out.println("Username sudah terdaftar.\n");
                        } else {
                            User newUser = new User(username, password, email, nik, noTelepon);
                            userDatabase.put(username, newUser);
                            System.out.println("Registrasi berhasil!\n");
                        }
                    } else if (pilihan == 2) { // Login
                        System.out.print("Username: ");
                        String username = scanner.nextLine().trim();
                        System.out.print("Password: ");
                        String password = scanner.nextLine().trim();

                        if (userDatabase.containsKey(username) && userDatabase.get(username).getPassword().equals(password)) {
                            currentUser = username;
                            System.out.println("Login berhasil!\n");
                        } else {
                            System.out.println("Username atau password salah.\n");
                        }
                    } else if (pilihan == 3) { // Exit
                        System.out.println("Terima kasih sudah menggunakan layanan kami!");
                        return;
                    } else {
                        System.out.println("Pilihan tidak valid.\n");
                    }
                }

                // Menu Utama
                while (currentUser != null) {
                    System.out.println("\n=== Menu Utama ===");
                    System.out.println("1. Tampilkan Tiket");
                    System.out.println("2. Booking Tiket");
                    System.out.println("3. Tampilkan Pesanan");
                    System.out.println("4. Tampilkan Tagihan");
                    System.out.println("5. Lunasi Pesanan");
                    System.out.println("6. Tampilkan Histori");
                    System.out.println("7. Logout");
                    System.out.println("8. Exit");
                    System.out.print("Pilih: ");

                    int menu;
                    try {
                        menu = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Input tidak valid. Harap masukkan angka.");
                        continue;
                    }

                    switch (menu) {
                        case 1: // Tampilkan Tiket
                            tiketManager.tampilkanKategori();
                            break;

                        case 2: // Booking Tiket
                            System.out.println("=== Pilih Kategori Tiket ===");
                            Map<Integer, String> pilihanKategori = new HashMap<>();
                            int nomor = 1;

                            for (String kategori : tiketManager.getStokTiket().keySet()) {
                                System.out.println(nomor + ". " + kategori);
                                pilihanKategori.put(nomor, kategori);
                                nomor++;
                            }

                            System.out.print("Masukkan nomor kategori tiket: ");
                            int nomorPilihan;
                            try {
                                nomorPilihan = Integer.parseInt(scanner.nextLine());
                            } catch (NumberFormatException e) {
                                System.out.println("Input harus berupa angka.");
                                break;
                            }

                            String kategoriDipilih = pilihanKategori.get(nomorPilihan);
                            if (kategoriDipilih == null) {
                                System.out.println("Pilihan tidak valid.");
                                break;
                            }

                            System.out.print("Jumlah Tiket (Maksimal 2): ");
                            int jumlah;
                            try {
                                jumlah = Integer.parseInt(scanner.nextLine());
                            } catch (NumberFormatException e) {
                                System.out.println("Jumlah tiket harus berupa angka.");
                                break;
                            }

                            pemesananManager.bookingTiket(currentUser, kategoriDipilih, jumlah, tiketManager);
                            break;

                        case 3: // Tampilkan Pesanan
                            pemesananManager.tampilkanPesanan(currentUser);
                            break;

                        case 4: // Tampilkan Tagihan
                            pembayaranManager.tampilkanTagihan(currentUser, pemesananManager, tiketManager);
                            break;

                        case 5: // Lunasi Pesanan
                            pembayaranManager.lunasiPesanan(currentUser, pemesananManager, tiketManager, scanner);
                            break;

                        case 6: // Tampilkan Histori
                            pemesananManager.tampilkanHistori(currentUser);
                            break;

                        case 7: // Logout
                            System.out.println("\n=== Logout ===");
                            System.out.println("Logout berhasil. Anda harus login kembali untuk mengakses menu.\n");
                            currentUser = null; // Reset user yang sedang login
                            break;

                        case 8: // Exit
                            System.out.println("Terima kasih sudah menggunakan layanan kami!");
                            return;

                        default:
                            System.out.println("Pilihan tidak valid.");
                    }
                }
            }
        }
    }
}

// Kelas User untuk menyimpan data pengguna
class User {
    private String username;
    private String password;
    private String email;
    private String nik;
    private String noTelepon;

    public User(String username, String password, String email, String nik, String noTelepon) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.nik = nik;
        this.noTelepon = noTelepon;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return "Username: " + username +
            ", Email: " + email +
            ", NIK: " + nik +
            ", No Telepon: " + noTelepon;
    }
}