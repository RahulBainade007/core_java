package multithreding;
import java.util.ArrayList;
import java.util.Collections;

import collection.Product;

public class ProductSorting {

    public static void main(String[] args) {

        ArrayList<Product> list = new ArrayList<>();

        list.add(new Product(101, "Laptop", 55000.0));
        list.add(new Product(102, "Mouse", 500.0));
        list.add(new Product(103, "Keyboard", 1500.0));
        list.add(new Product(104, "Camera", 25000.0));

        System.out.println("Before Sorting:");
        list.forEach(System.out::println);

        Collections.sort(list);

        System.out.println("\nAfter Sorting:");
        list.forEach(System.out::println);
    }
}