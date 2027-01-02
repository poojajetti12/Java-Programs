package Collection;
import java.util.*;
class Product1 implements Comparable<Product1> {

    int id;
    String productName;
    String category;
    double price;

    Product1(int id, String productName, String category, double price) {
        this.id = id;
        this.productName = productName;
        this.category = category;
        this.price = price;
    }

    // Natural sorting based on ID
    @Override
    public int compareTo(Product1 p) {
        return Integer.compare(this.id, p.id);
    }

    @Override
    public String toString() {
        return id + " " + productName + " " + category + " " + price;
    }
}

 class ProductInventory {

    public static void main(String[] args) {

        TreeSet<Product1> product1s = new TreeSet<>();

        product1s.add(new Product1(101, "Laptop", "Electronics", 50000));
        product1s.add(new Product1(102, "Mobile", "Electronics", 20000));
        product1s.add(new Product1(103, "Keyboard", "Accessories", 1500));
        product1s.add(new Product1(104, "Mouse", "Accessories", 1500));
        product1s.add(new Product1(105, "Monitor", "Electronics", 12000));

        // Duplicate ID
        product1s.add(new Product1(101, "Tablet", "Electronics", 30000));

        System.out.println("All Unique Products:");

        for (Product1 p : product1s) {
            System.out.println(p);
        }

        System.out.println("\nTotal Unique Products: " + product1s.size());

        // Sorting by price and name
        TreeSet<Product1> priceSort = new TreeSet<>(
            Comparator.comparingDouble((Product1 p) -> p.price)
                      .thenComparing(p -> p.productName)
        );

        priceSort.addAll(product1s);

        System.out.println("\nProducts Sorted by Price:");

        for (Product1 p : priceSort) {
            System.out.println(p);
        }

        // Sorting by name
        ArrayList<Product1> nameSort = new ArrayList<>(product1s);

        nameSort.sort(Comparator.comparing(p -> p.productName));

        System.out.println("\nProducts Sorted by Name:");

        for (Product1 p : nameSort) {
            System.out.println(p);
        }

        System.out.println("\nOriginal Collection:");

        for (Product1 p : product1s) {
            System.out.println(p);
        }
    }
}