package Module3_Activity2;


import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Activity2 {

    // Shared data structures
    private static final Set<String> products = new HashSet<>();
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        seedInitialData(); // 5 initial products

        int choice;
        do {
            printMenu();
            choice = readInt("Enter choice (1-4): ");

            switch (choice) {
                case 1:
                    searchProduct();
                    break;
                case 2:
                    addProduct();
                    break;
                case 3:
                    printAllAndCount();
                    break;
                case 4:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1–4.");
            }
        } while (choice != 4);

        input.close();
    }

    // ====== Menu ======
    private static void printMenu() {
        System.out.println("\n===== EJ Gadgets =====");
        System.out.println("1. Search a product");
        System.out.println("2. Add a product");
        System.out.println("3. Print all products and count");
        System.out.println("4. Exit");
    }

    // ====== Option 1: Search ======
    private static void searchProduct() {
        String name = readLine("Enter product name to search: ").trim();

        if (name.isEmpty()) {
            System.out.println("Product name cannot be empty.");
            return;
        }

        boolean found = products.contains(name);

        if (found) {
            // Show the exact stored casing for a nicer message
            String stored = products.stream()
                    .filter(p -> p.equalsIgnoreCase(name))
                    .findFirst()
                    .orElse(name);
            System.out.println("Found: " + stored);
        } else {
            System.out.println("Not found: " + name);
        }
    }

    // ====== Option 2: Add ======
    private static void addProduct() {
        String name = readLine("Enter product name to add: ").trim();

        if (name.isEmpty()) {
            System.out.println("Product name cannot be empty.");
            return;
        }

        // Prevent duplicates case-insensitively
        boolean exists = products.stream()
                .anyMatch(p -> p.equalsIgnoreCase(name));

        if (exists) {
            System.out.println("Product already exists: " + name + " (duplicate prevented)");
            return;
        }

        products.add(name);
        System.out.println("Added: " + name);
    }

    // ====== Option 3: Print all + count ======
    private static void printAllAndCount() {
        System.out.println("\n=== Products in Set ===");
        if (products.isEmpty()) {
            System.out.println("(No products)");
        } else {
            int i = 1;
            for (String p : products) {
                System.out.printf("%d) %s%n", i++, p);
            }
        }
        System.out.println("Total unique products: " + products.size());
    }

    // ====== Helpers ======
    private static void seedInitialData() {
        products.add("Laptop");
        products.add("Mouse");
        products.add("Keyboard");
        products.add("Monitor");
        products.add("Printer");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (input.hasNextInt()) {
                int value = input.nextInt();
                input.nextLine(); // consume newline
                return value;
            } else {
                System.out.println("Please enter a valid number.");
                input.nextLine(); // clear invalid token
            }
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return input.nextLine();
    }
}

