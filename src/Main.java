import java.util.ArrayList;
import java.util.Scanner;

// Class MenuItem untuk menyimpan data makanan/minuman
class MenuItem {
    String nama;
    double harga;

    MenuItem(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }
}

// Class Pesanan untuk menyimpan daftar menu yang dipesan
class Pesanan {
    ArrayList<MenuItem> daftarPesanan = new ArrayList<>();
    double totalHarga;

    // Method untuk menambah pesanan
    void tambahPesanan(MenuItem item) {
        daftarPesanan.add(item);
        totalHarga += item.harga;
    }

    // Method untuk menghitung total dengan pajak dan diskon
    double hitungTotalAkhir() {
        double pajak = totalHarga * 0.1; // 10%
                double diskon = (totalHarga > 100000) ? totalHarga * 0.05 : 0;
                return totalHarga + pajak - diskon;
    }

    // Method untuk mencetak nota pembelian
    void cetakNota() {
        System.out.println("\n===== NOTA PEMBELIAN RESTO PINTAR =====");
        for (MenuItem item : daftarPesanan) {
            System.out.printf("%-20s Rp%.0f\n", item.nama, item.harga);
        }
        System.out.println("---------------------------------------");
        System.out.printf("Subtotal       : Rp%.0f\n", totalHarga);
        System.out.printf("Pajak (10%%)     : Rp%.0f\n", totalHarga * 0.1);
        if (totalHarga > 100000) {
            System.out.printf("Diskon (5%%)     : Rp%.0f\n", totalHarga * 0.05);
        }
        System.out.println("---------------------------------------");
        System.out.printf("Total Bayar     : Rp%.0f\n", hitungTotalAkhir());
        System.out.println("=======================================\n");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Pesanan pesanan = new Pesanan();

        // Daftar menu
        MenuItem[] menu = {
                new MenuItem("Nasi Goreng Spesial", 25000),
                new MenuItem("Ayam Bakar Madu", 30000),
                new MenuItem("Sate Taichan", 20000),
                new MenuItem("Es Teh Manis", 5000),
                new MenuItem("Jus Alpukat", 10000)
        };

        int pilihan;
        do {
            System.out.println("\n=== MENU RESTO PINTAR ===");
            for (int i = 0; i < menu.length; i++) {
                System.out.printf("%d. %-20s Rp%.0f\n", (i + 1), menu[i].nama, menu[i].harga);
            }
            System.out.println("6. Cetak Nota & Keluar");
            System.out.print("Pilih menu (1-6): ");
            pilihan = input.nextInt();

            if (pilihan >= 1 && pilihan <= 5) {
                pesanan.tambahPesanan(menu[pilihan - 1]);
                System.out.println(menu[pilihan - 1].nama + " telah ditambahkan ke pesanan.");
            } else if (pilihan == 6) {
                pesanan.cetakNota();
            } else {
                System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 6);

        System.out.println("Terima kasih telah memesan di Resto Pintar!");
        input.close();
    }
}
