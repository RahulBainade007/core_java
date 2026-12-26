package collection;

import java.util.ArrayList;
import java.util.Comparator;

public class CustomerSorting {

    public static void main(String[] args) {

        ArrayList<Customer> list = new ArrayList<>();

        list.add(new Customer(103, "Rahul", 2500.0));
        list.add(new Customer(101, "priya", 5000.0));
        list.add(new Customer(102, "Amit", 1500.0));

        System.out.println("Sorting by Number:");
        list.sort(Comparator.comparing(Customer::getCustomerNumber));
        list.forEach(System.out::println);

        System.out.println("\nSorting by Name:");
        list.sort(Comparator.comparing(Customer::getCustomerName));
        list.forEach(System.out::println);

        System.out.println("\nSorting by Bill:");
        list.sort(Comparator.comparing(Customer::getCustomerBill).reversed());
        list.forEach(System.out::println);
    }
}