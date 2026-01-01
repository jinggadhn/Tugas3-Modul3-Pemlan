package Tugas2;

import java.util.Scanner;

/**
 * Class CashierSkincare
 * <p>
 * Program kasir sederhana berbasis console untuk
 * pembelian produk skincare. Pengguna dapat memilih
 * produk dari menu dan sistem akan menampilkan
 * struk pembelian beserta diskon.
 * </p>
 */
class CashierSkincare {

    /**
     * Method utama untuk menjalankan program.
     *
     * @param args argumen bawaan dari Java
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Daftar menu produk skincare
        MenuItem[] menu = {
                new MenuItem("Facial Wash", 25000),
                new MenuItem("Toner", 30000),
                new MenuItem("Serum", 50000),
                new MenuItem("Moisturizer", 40000),
                new MenuItem("Sunscreen", 35000)
        };

        int choice;

        do {
            System.out.println("\n===== CASHIER SKINCARE =====");
            for (int i = 0; i < menu.length; i++) {
                System.out.println((i + 1) + ". " + menu[i].getName()
                        + " - Rp " + menu[i].getPrice());
            }
            System.out.println("0. Exit");
            System.out.print("Pilih menu: ");

            choice = sc.nextInt();

            if (choice >= 1 && choice <= menu.length) {
                MenuItem selected = menu[choice - 1];
                printReceipt(selected);
            }

        } while (choice != 0);

        sc.close();
    }

    /**
     * Menampilkan struk pembelian produk skincare.
     *
     * @param item objek MenuItem yang dipilih oleh pengguna
     */
    static void printReceipt(MenuItem item) {
        System.out.println("\n===== STRUK PEMBELIAN =====");
        System.out.println("Produk : " + item.getName());
        System.out.println("Harga  : Rp " + item.getPrice());
        System.out.println("Diskon 10% : Rp " + item.calculateDiscount(0.1));
        System.out.println("Total Bayar : Rp " + item.calculateTotalPrice());
        System.out.println("==========================");
    }
}
