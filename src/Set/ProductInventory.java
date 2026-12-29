package Set;
import java.util.*;
class ProductInventory implements Comparable<Product> {

    int id;
    String name;
    String category;
    double price;

    ProductInventory(int id, String name, String category, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    // Sorting by ID (Natural Sorting)
    @Override
    public int compareTo(Product p) {
        return Integer.compare(this.id, p.id);
    }

    @Override
    public String toString() {
        return id + " " + name + " " + category + " " + price;
    }
}

// Sorting by Price
class PriceComparator implements Comparator<Product> {

    @Override
    public int compare(Product p1, Product p2) {
        int result = Double.compare(p1.price, p2.price);
        return result != 0 ? result : Integer.compare(p1.id, p2.id);
    }
}

// Sorting by Name
class ProductNameComparator implements Comparator<Product> {

    @Override
    public int compare(Product p1, Product p2) {
        int result = p1.name.compareTo(p2.name);
        return result != 0 ? result : Integer.compare(p1.id, p2.id);
    }
}

public class ProductInventory {

    public static void main(String[] args) {

        // Sorting by ID
        TreeSet<Product> products = new TreeSet<>();

        products.add(new Product(101, "Laptop", "Electronics", 50000));
        products.add(new Product(102, "Mobile", "Electronics", 20000));
        products.add(new Product(103, "Shoes", "Fashion", 3000));
        products.add(new Product(104, "Watch", "Accessories", 3000));
        products.add(new Product(105, "Keyboard", "Electronics", 1500));
        products.add(new Product(106, "Mouse", "Electronics", 800));

        // Duplicate ID
        products.add(new Product(101, "Gaming Laptop", "Electronics", 70000));

        System.out.println("Products sorted by ID:");

        for (Product p : products) {
            System.out.println(p);
        }
        System.out.println("Total unique products: " + products.size());

        // Sorting by Price
        TreeSet<Product> priceSet = new TreeSet<>(new PriceComparator());
        priceSet.addAll(products);

        System.out.println("\nProducts sorted by Price:");

        for (Product p : priceSet) {
            System.out.println(p);
        }

        // Sorting by Name
        TreeSet<Product> nameSet = new TreeSet<>(new ProductNameComparator());
        nameSet.addAll(products);
        System.out.println("\nProducts sorted by Name:");
        for (Product p : nameSet) {
            System.out.println(p);
        }
        // Original collection
        System.out.println("\nOriginal collection:");

        for (Product p : products) {
            System.out.println(p);
        }
    }
}
