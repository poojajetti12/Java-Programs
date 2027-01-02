package Set;
import java.util.*;
//class ProductInventory implements Comparable<Product1> {

//    int id;
//    String name;
//    String category;
//    double price;
//
//    ProductInventory(int id, String name, String category, double price) {
//        this.id = id;
//        this.name = name;
//        this.category = category;
//        this.price = price;
//    }
//
//    // Sorting by ID (Natural Sorting)
//    @Override
//    public int compareTo(Product1 p) {
//        //return Integer.compare(this.id, p.id);
//    }
//
//    @Override
//    public String toString() {
//        return id + " " + name + " " + category + " " + price;
//    }
//}
//
//// Sorting by Price
//class PriceComparator implements Comparator<Product1> {
//
//    @Override
//    public int compare(Product1 p1, Product1 p2) {
//        int result = Double.compare(p1.price, p2.price);
//        return result != 0 ? result : Integer.compare(p1.id, p2.id);
//    }
//}
//
//// Sorting by Name
//class ProductNameComparator implements Comparator<Product1> {
//
//    @Override
//    public int compare(Product1 p1, Product1 p2) {
//        int result = p1.name.compareTo(p2.name);
//        return result != 0 ? result : Integer.compare(p1.id, p2.id);
//    }
//}
//
//public class ProductInventory {
//
//    public static void main(String[] args) {
//
//        // Sorting by ID
//        TreeSet<Product1> products = new TreeSet<>();
//
//        products.add(new Product1(101, "Laptop", "Electronics", 50000));
//        products.add(new Product1(102, "Mobile", "Electronics", 20000));
//        products.add(new Product1(103, "Shoes", "Fashion", 3000));
//        products.add(new Product1(104, "Watch", "Accessories", 3000));
//        products.add(new Product1(105, "Keyboard", "Electronics", 1500));
//        products.add(new Product1(106, "Mouse", "Electronics", 800));
//
//        // Duplicate ID
//        products.add(new Product1(101, "Gaming Laptop", "Electronics", 70000));
//
//        System.out.println("Products sorted by ID:");
//
//        for (Product1 p : products) {
//            System.out.println(p);
//        }
//        System.out.println("Total unique products: " + products.size());
//
//        // Sorting by Price
//        TreeSet<Product1> priceSet = new TreeSet<>(new PriceComparator());
//        priceSet.addAll(products);
//
//        System.out.println("\nProducts sorted by Price:");
//
//        for (Product1 p : priceSet) {
//            System.out.println(p);
//        }
//
//        // Sorting by Name
//        TreeSet<Product1> nameSet = new TreeSet<>(new ProductNameComparator());
//        nameSet.addAll(products);
//        System.out.println("\nProducts sorted by Name:");
//        for (Product1 p : nameSet) {
//            System.out.println(p);
//        }
//        // Original collection
//        System.out.println("\nOriginal collection:");
//
//        for (Product1 p : products) {
//            System.out.println(p);
//        }
//    }
//}
