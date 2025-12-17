package Module3_Activity3;


import java.util.*;

public class Activity3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, Double> products = new HashMap<>();

        // 1. Initialize with 5 products
        products.put("Laptop", 55000.0);
        products.put("Phone", 45000.0);
        products.put("Headphones", 2500.0);
        products.put("Monitor", 10000.0);
        products.put("Keyboard", 3200.0);

        int choice;
        do {
            // 2. Display menu
            System.out.println("\nSelect an option:");
            System.out.println("1. Search a product");
            System.out.println("2. Add a product");
            System.out.println("3. Print all products and prices");
            System.out.println("4. Find the cheapest product");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    // Search a product
                    System.out.print("Enter product name to search: ");
                    String searchName = scanner.nextLine();
                    if (products.containsKey(searchName)) {
                        System.out.println(searchName + " costs " + products.get(searchName));
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 2:
                    // Add a product
                    System.out.print("Enter product name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter product price: ");
                    double newPrice = scanner.nextDouble();
                    products.put(newName, newPrice);
                    System.out.println("Product added successfully.");
                    break;

                case 3:
                    // Print all products
                    System.out.println("Products and Prices:");
                    for (Map.Entry<String, Double> entry : products.entrySet()) {
                        System.out.println(entry.getKey() + " : " + entry.getValue());
                    }
                    break;

                case 4:
                    // Find cheapest product
                    String cheapestProduct = null;
                    double cheapestPrice = Double.MAX_VALUE;
                    for (Map.Entry<String, Double> entry : products.entrySet()) {
                        if (entry.getValue() < cheapestPrice) {
                            cheapestPrice = entry.getValue();
                            cheapestProduct = entry.getKey();
                        }
                    }
                    System.out.println("Cheapest product: " + cheapestProduct + " costs " + cheapestPrice);
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}
