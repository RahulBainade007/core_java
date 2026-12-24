import java.util.*;

class Product { int id; String name; int quantity; double price;

public Product(int id, String name, int quantity, double price) {
    this.id = id;
    this.name = name;
    this.quantity = quantity;
    this.price = price;
}

public String toString() {
    return id + " | " + name + " | Qty: " + quantity + " | Price: Rs." + price;
}

}

public class InventoryBillingSystem { static Map<Integer, Product> inventory = new HashMap<>(); static Scanner scanner = new Scanner(System.in);

public static void main(String[] args) {
    while (true) {
        System.out.println("\n1. Add Product\n2. View Inventory\n3. Bill Product\n4. Exit");
        System.out.print("Choose an option: ");
        int choice = scanner.nextInt();
        switch (choice) {
            case 1 -> addProduct();
            case 2 -> viewInventory();
            case 3 -> billProduct();
            case 4 -> System.exit(0);
            default -> System.out.println("Invalid option. Try again.");
        }
    }
}

static void addProduct() {
    System.out.print("Enter product ID: ");
    int id = scanner.nextInt();
    scanner.nextLine();
    System.out.print("Enter product name: ");
    String name = scanner.nextLine();
    System.out.print("Enter quantity: ");
    int qty = scanner.nextInt();
    System.out.print("Enter price: ");
    double price = scanner.nextDouble();

    inventory.put(id, new Product(id, name, qty, price));
    System.out.println("Product added successfully.");
}

static void viewInventory() {
    if (inventory.isEmpty()) {
        System.out.println("Inventory is empty.");
    } else {
        System.out.println("\nCurrent Inventory:");
        inventory.values().forEach(System.out::println);
    }
}

static void billProduct() {
    double total = 0;
    List<Product> billedItems = new ArrayList<>();

    while (true) {
        System.out.print("\nEnter Product ID to bill (0 to finish): ");
        int id = scanner.nextInt();
        if (id == 0) break;

        if (inventory.containsKey(id)) {
            Product product = inventory.get(id);
            System.out.print("Enter quantity to bill: ");
            int qty = scanner.nextInt();

            if (qty <= product.quantity) {
                product.quantity -= qty;
                billedItems.add(new Product(id, product.name, qty, product.price));
                total += qty * product.price;
            } else {
                System.out.println("Not enough stock available.");
            }
        } else {
            System.out.println("Product not found.");
        }
    }

    if (!billedItems.isEmpty()) {
        System.out.println("\nBILL RECEIPT:");
        billedItems.forEach(p -> System.out.println(p.name + " x" + p.quantity + " - Rs." + (p.price * p.quantity)));
        System.out.println("Total Amount: Rs." + total);
    } else {
        System.out.println("No items billed.");
    }
}

}