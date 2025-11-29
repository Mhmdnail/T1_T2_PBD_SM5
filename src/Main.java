import java.util.Scanner;

class Menu {
    String nama;
    double harga;
    String kategori; // "Makanan" atau "Minuman"

    Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Data menu restoran
        Menu[] daftarMenu = {
                new Menu("Nasi Goreng", 25000, "Makanan"),
                new Menu("Nasi Padang", 30000, "Makanan"),
                new Menu("Ayam Bakar", 35000, "Makanan"),
                new Menu("Sate Ayam", 28000, "Makanan"),
                new Menu("Es Teh Manis", 8000, "Minuman"),
                new Menu("Jus Jeruk", 12000, "Minuman"),
                new Menu("Air Mineral", 5000, "Minuman"),
                new Menu("Kopi Hitam", 10000, "Minuman")
        };

        boolean lanjut = true;

        while (lanjut) {
            System.out.println("\n===== MENU RESTORAN =====");
            System.out.println("\n-- Makanan --");
            for (Menu m : daftarMenu)
                if (m.kategori.equals("Makanan"))
                    System.out.println(m.nama + " - Rp " + m.harga);

            System.out.println("\n-- Minuman --");
            for (Menu m : daftarMenu)
                if (m.kategori.equals("Minuman"))
                    System.out.println(m.nama + " - Rp " + m.harga);

            System.out.println("\nMaksimal 4 pesanan (contoh input: Nasi Padang = 2)");
            int jumlahPesanan = 0;
            boolean validInput = false;

            // Validasi input jumlah pesanan
            while (!validInput) {
                System.out.print("Masukkan jumlah menu yang ingin dipesan: ");
                String inputStr = input.nextLine();
                try {
                    jumlahPesanan = Integer.parseInt(inputStr);
                    if (jumlahPesanan > 0 && jumlahPesanan <= 4)
                        validInput = true;
                    else
                        System.out.println("Maksimal hanya 4 pesanan dan minimal 1!");
                } catch (NumberFormatException e) {
                    System.out.println("Input harus berupa angka!");
                }
            }

            String[] namaPesanan = new String[jumlahPesanan];
            int[] jumlahItem = new int[jumlahPesanan];
            double[] subtotal = new double[jumlahPesanan];
            String[] kategoriPesanan = new String[jumlahPesanan];

            double totalBiaya = 0;

            // Input pesanan
            for (int i = 0; i < jumlahPesanan; i++) {
                System.out.println("\nPesanan ke-" + (i + 1));
                System.out.print("Nama Menu: ");
                namaPesanan[i] = input.nextLine();

                boolean validJumlah = false;
                while (!validJumlah) {
                    System.out.print("Jumlah: ");
                    String jmlStr = input.nextLine();
                    try {
                        jumlahItem[i] = Integer.parseInt(jmlStr);
                        if (jumlahItem[i] > 0)
                            validJumlah = true;
                        else
                            System.out.println("Jumlah harus lebih dari 0!");
                    } catch (NumberFormatException e) {
                        System.out.println("Masukkan angka yang benar!");
                    }
                }

                boolean ditemukan = false;
                for (Menu m : daftarMenu) {
                    if (m.nama.equalsIgnoreCase(namaPesanan[i])) {
                        subtotal[i] = m.harga * jumlahItem[i];
                        totalBiaya += subtotal[i];
                        kategoriPesanan[i] = m.kategori;
                        ditemukan = true;
                        break;
                    }
                }

                if (!ditemukan) {
                    System.out.println("Menu tidak ditemukan, harga dianggap Rp 0.");
                    subtotal[i] = 0;
                    kategoriPesanan[i] = "Tidak Diketahui";
                }
            }

            // Hitung pajak dan biaya layanan
            double pajak = totalBiaya * 0.10;
            double biayaLayanan = 20000;

            // Inisialisasi promo & diskon
            double potonganPromo = 0;
            double diskon = 0;
            double totalAkhir = totalBiaya;

            // 🔹 Promo: Beli 1 Gratis 1 hanya 1 kali untuk minuman
            if (totalBiaya > 50000) {
                double hargaMinumanTermurah = Double.MAX_VALUE;
                boolean adaMinuman = false;

                for (int i = 0; i < jumlahPesanan; i++) {
                    if (kategoriPesanan[i].equalsIgnoreCase("Minuman") && jumlahItem[i] > 0) {
                        for (Menu m : daftarMenu) {
                            if (m.nama.equalsIgnoreCase(namaPesanan[i])) {
                                adaMinuman = true;
                                if (m.harga < hargaMinumanTermurah) {
                                    hargaMinumanTermurah = m.harga;
                                }
                                break;
                            }
                        }
                    }
                }

                if (adaMinuman) {
                    potonganPromo = hargaMinumanTermurah;
                    System.out
                            .println("\n Promo aktif: Beli 1 Gratis 1 (hanya 1 kali) - Potongan Rp " + potonganPromo);
                }
            }

            // 🔹 Diskon 10% jika total > 100.000
            if (totalBiaya > 100000) {
                diskon = (totalBiaya * 0.10);
            }

            // Hitung total akhir
            totalAkhir = totalBiaya - diskon - potonganPromo + pajak + biayaLayanan;

            // Cetak struk
            System.out.println("\n===== STRUK PEMBAYARAN =====");
            for (int i = 0; i < jumlahPesanan; i++) {
                System.out.printf("%-15s x %-2d = Rp %.0f%n", namaPesanan[i], jumlahItem[i], subtotal[i]);
            }

            System.out.println("\nSubtotal: Rp " + totalBiaya);
            System.out.println("Pajak (10%): Rp " + pajak);
            System.out.println("Biaya Layanan: Rp " + biayaLayanan);

            if (diskon > 0) {
                System.out.println("Diskon 10%: -Rp " + diskon);
            }
            if (potonganPromo > 0) {
                System.out.println("Promo: Beli 1 Gratis 1 (minuman) - Potongan Rp " + potonganPromo);
            }

            System.out.println("---------------------------");
            System.out.println("Total Bayar: Rp " + totalAkhir);
            System.out.println("===========================");
            System.out.println("Terima kasih telah berkunjung!");

            // Tanya apakah mau ulang
            System.out.print("\nApakah ingin melakukan pemesanan lagi? (y/n): ");
            String jawab = input.nextLine().trim().toLowerCase();
            if (!jawab.equals("y")) {
                lanjut = false;
                System.out.println("\nProgram selesai. Sampai jumpa lagi!");
            }
        }

        input.close();
    }
}
