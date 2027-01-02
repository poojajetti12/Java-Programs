package Set;
public class Product implements Comparable<Product> {

    private int productId;
    private String productName;
    private String category;
    private double price;

    public Product(int productId, String productName,
                   String category, double price) {

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    // Sorting based on Product1 ID
    @Override
    public int compareTo(Product p) {
        return Integer.compare(this.productId, p.productId);
    }

    @Override
    public String toString() {
        return productId + " | " + productName + " | "
                + category + " | " + price;
    }
}

