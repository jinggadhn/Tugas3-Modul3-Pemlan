package Tugas2;

/**
 * Class Product
 * Merepresentasikan produk skincare
 * yang dapat dibeli oleh pelanggan.
 */
public class Product implements Purchasable {

    protected String name;
    protected int price;

    /**
     * Constructor Product
     */
    public Product(String name, int price) {
        this.name = this.name;
        this.price = this.price;
    }

    /**
     * Mengambil nama produk
     * @return nama produk
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Mengambil harga produk
     * @return harga produk
     */
    @Override
    public int getPrice() {
        return price;
    }
}

