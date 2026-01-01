package Tugas2;

/**
 * Interface Purchasable
 * Digunakan untuk merepresentasikan objek
 * yang dapat dibeli dan memiliki harga.
 */
public interface Purchasable {

    /**
     * Mengambil nama produk
     * @return nama produk
     */
    String getName();

    /**
     * Mengambil harga produk
     * @return harga produk
     */
    int getPrice();
}
