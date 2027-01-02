package Collection;

import java.util.*;

class Product implements Comparable<Product> {

    int productId;
    String productName;
    double price;

    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    // 1. Comparable - Sort by Product ID
    @Override
    public int compareTo(Product p) {
        return Integer.compare(this.productId, p.productId);
    }

    // Display product details
    @Override
    public String toString() {
        return "ID: " + productId +
               ", Name: " + productName +
               ", Price: " + price;
    }
}

 class ProductManagement {

    public static void main(String[] args) {

        // 2. Store products in TreeSet
        TreeSet<Product> products = new TreeSet<>();

        products.add(new Product(105, "Laptop", 50000));
        products.add(new Product(102, "Mobile", 20000));
        products.add(new Product(103, "Keyboard", 1500));
        products.add(new Product(104, "Mouse", 1000));
        products.add(new Product(101, "Monitor", 12000));

        // Duplicate product ID
        products.add(new Product(101, "Tablet", 30000));

        // Display products sorted by ID
        System.out.println("Products Sorted by ID:");

        for (Product p : products) {
            System.out.println(p);
        }

        System.out.println("\nTotal Unique Products: " + products.size());

        // 3. Comparator - Sort by Price
        TreeSet<Product> priceSort = new TreeSet<>(
            Comparator.comparingDouble((Product p) -> p.price)
                      .thenComparingInt(p -> p.productId)
        );

        priceSort.addAll(products);

        System.out.println("\nProducts Sorted by Price:");

        for (Product p : priceSort) {
            System.out.println(p);
        }

        // 4. Comparator - Sort by Product Name
        TreeSet<Product> nameSort = new TreeSet<>(
            Comparator.comparing((Product p) -> p.productName)
                      .thenComparingInt(p -> p.productId)
        );

        nameSort.addAll(products);

        System.out.println("\nProducts Sorted by Name:");

        for (Product p : nameSort) {
            System.out.println(p);
        }

        // Original collection
        System.out.println("\nOriginal Collection (ID Order):");

        for (Product p : products) {
            System.out.println(p);
        }
    }
}