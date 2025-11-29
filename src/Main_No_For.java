import java.util.Scanner;

class Menu {
    String nama;
    double harga;
    String kategori;

    Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

public class Main_No_For {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Data Menu
        Menu[] menu = {
                new Menu("Nasi Goreng", 25000, "Makanan"),
                new Menu("Sate Ayam", 28000, "Makanan"),
                new Menu("Mie Ayam", 20000, "Makanan"),
                new Menu("Ayam Geprek", 22000, "Makanan"),
                new Menu("Es Teh Manis", 4000, "Minuman"),
                new Menu("Jus Alpukat", 10000, "Minuman"),
                new Menu("Kopi Hitam", 7000, "Minuman"),
                new Menu("Air Mineral", 5000, "Minuman")
        };

        // Tampilkan Menu
        System.out.println("==== MENU MAKANAN ====");
        System.out.println("1. " + menu[0].nama + " - Rp" + menu[0].harga);
        System.out.println("2. " + menu[1].nama + " - Rp" + menu[1].harga);
        System.out.println("3. " + menu[2].nama + " - Rp" + menu[2].harga);
        System.out.println("4. " + menu[3].nama + " - Rp" + menu[3].harga);

        System.out.println("==== MENU MINUMAN ====");
        System.out.println("5. " + menu[4].nama + " - Rp" + menu[4].harga);
        System.out.println("6. " + menu[5].nama + " - Rp" + menu[5].harga);
        System.out.println("7. " + menu[6].nama + " - Rp" + menu[6].harga);
        System.out.println("8. " + menu[7].nama + " - Rp" + menu[7].harga);

        System.out.println("\nMaksimal 4 menu. Input nomor menu dan jumlahnya!");

        // Input Pesanan
        double subtotal = 0;
        boolean adaMinuman = false;
        double minHargaMinuman = Double.MAX_VALUE;

        System.out.print("Pesanan 1 (nomor menu): ");
        int p1 = sc.nextInt();
        System.out.print("Jumlah: ");
        int j1 = sc.nextInt();
        subtotal += menu[p1 - 1].harga * j1;
        if (menu[p1 - 1].kategori.equalsIgnoreCase("Minuman")) {
            adaMinuman = true;
            if (menu[p1 - 1].harga < minHargaMinuman)
                minHargaMinuman = menu[p1 - 1].harga;
        }

        System.out.print("Apakah ingin tambah pesanan lagi? (y/n): ");
        String next = sc.next();

        if (next.equalsIgnoreCase("y")) {
            System.out.print("Pesanan 2 (nomor menu): ");
            int p2 = sc.nextInt();
            System.out.print("Jumlah: ");
            int j2 = sc.nextInt();
            subtotal += menu[p2 - 1].harga * j2;
            if (menu[p2 - 1].kategori.equalsIgnoreCase("Minuman")) {
                adaMinuman = true;
                if (menu[p2 - 1].harga < minHargaMinuman)
                    minHargaMinuman = menu[p2 - 1].harga;
            }

            System.out.print("Apakah ingin tambah pesanan lagi? (y/n): ");
            next = sc.next();

            if (next.equalsIgnoreCase("y")) {
                System.out.print("Pesanan 3 (nomor menu): ");
                int p3 = sc.nextInt();
                System.out.print("Jumlah: ");
                int j3 = sc.nextInt();
                subtotal += menu[p3 - 1].harga * j3;
                if (menu[p3 - 1].kategori.equalsIgnoreCase("Minuman")) {
                    adaMinuman = true;
                    if (menu[p3 - 1].harga < minHargaMinuman)
                        minHargaMinuman = menu[p3 - 1].harga;
                }

                System.out.print("Apakah ingin tambah pesanan lagi? (y/n): ");
                next = sc.next();

                if (next.equalsIgnoreCase("y")) {
                    System.out.print("Pesanan 4 (nomor menu): ");
                    int p4 = sc.nextInt();
                    System.out.print("Jumlah: ");
                    int j4 = sc.nextInt();
                    subtotal += menu[p4 - 1].harga * j4;
                    if (menu[p4 - 1].kategori.equalsIgnoreCase("Minuman")) {
                        adaMinuman = true;
                        if (menu[p4 - 1].harga < minHargaMinuman)
                            minHargaMinuman = menu[p4 - 1].harga;
                    }
                }
            }
        }

        // Promo & Diskon
        double promo = 0;
        if (subtotal > 50000 && adaMinuman) {
            promo = minHargaMinuman; // beli 1 gratis 1 hanya 1x
        }

        double subtotalPromo = subtotal - promo;
        double diskon = 0;
        if (subtotalPromo > 100000) {
            diskon = subtotalPromo * 0.1;
        }

        double pajak = subtotalPromo * 0.1;
        double service = 20000;
        double total = subtotalPromo + pajak + service - diskon;

        // Struk Pembayaran
        System.out.println("\n===== STRUK PEMBAYARAN =====");
        System.out.println("Subtotal: Rp " + subtotal);
        if (promo > 0)
            System.out.println("Promo: -Rp " + promo + " (Beli 1 Gratis 1)");
        if (diskon > 0)
            System.out.println("Diskon 10%: -Rp " + diskon);
        System.out.println("Pajak (10%): Rp " + pajak);
        System.out.println("Biaya Layanan: Rp " + service);
        System.out.println("---------------------------");
        System.out.println("Total Bayar: Rp " + total);
        System.out.println("===========================");
        System.out.println("Terima kasih telah berkunjung!");
    }
}
