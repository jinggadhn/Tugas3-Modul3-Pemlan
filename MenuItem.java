package Tugas2;

/**
 * Class MenuItem
 * <p>
 * Merepresentasikan satu produk skincare yang
 * memiliki nama dan harga, serta mendukung
 * perhitungan diskon dan total pembayaran.
 * </p>
 */
class MenuItem {

    /** Nama produk skincare */
    private String name;

    /** Harga produk skincare */
    private int price;

    /**
     * Constructor MenuItem.
     *
     * @param name  nama produk
     * @param price harga produk
     */
    public MenuItem(String name, int price) {
        this.name = name;
        this.price = price;
    }

    /**
     * Mengambil nama produk.
     *
     * @return nama produk
     */
    public String getName() {
        return name;
    }

    /**
     * Mengambil harga produk.
     *
     * @return harga produk
     */
    public int getPrice() {
        return price;
    }

    /**
     * Menghitung besar diskon berdasarkan persentase.
     *
     * @param rate persentase diskon (contoh: 0.1 untuk 10%)
     * @return nilai diskon
     */
    public int calculateDiscount(double rate) {
        return (int) (price * rate);
    }

    /**
     * Menghitung total harga setelah diskon 10%.
     *
     * @return total harga yang harus dibayar
     */
    public int calculateTotalPrice() {
        return price - calculateDiscount(0.1);
    }
}
