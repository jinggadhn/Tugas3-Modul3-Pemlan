package Tugas2;

import java.util.Scanner;

/**
 * Class CashierSkincare
 * Aplikasi kasir sederhana untuk
 * pembelian produk skincare berbasis console.
 */
class CashierSkincare {

    public static final int EXIT_OPTION = 0;
    public static final int MIN_MENU = 1;
    public static final int MAX_MENU = 5;

    /**
     * Method utama program
     * @param args argument bawaan Java
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

                MenuItem[] menu = {
                        new MenuItem("Facial Wash", 25000),
                        new MenuItem("Toner", 30000),
                        new MenuItem("Serum", 50000),
                        new MenuItem("Moisturizer", 40000),
                        new MenuItem("Sunscreen", 35000)
                };

                int choice;

                do {
                    System.out.println("===== CASHIER SKINCARE =====");
                    for (int i = 0; i < menu.length; i++) {
                        System.out.println((i + 1) + ". " + menu[i].getName()
                                + " - Rp " + menu[i].getPrice());
                    }
                    System.out.println("0. Exit");
                    System.out.print("Pilih menu: ");

                    choice = sc.nextInt();

                    if (choice >= 1 && choice <= menu.length) {
                        MenuItem selected = menu[choice - 1];
                        System.out.println("Anda memilih: " + selected.getName());
                        System.out.println("Harga: Rp " + selected.getPrice());
                        System.out.println("Total pembayaran: Rp " + selected.getPrice());
                        System.out.println("Terima kasih telah berbelanja di Cashier Skincare!");
                    }

                } while (choice != 0);

                sc.close();
    }
}
