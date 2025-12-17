package Module3_Activity1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Activity1 {
	
// Shared inventory list across methods
	private static final List<String> tools = new ArrayList<>();
	
// ✅ Single Scanner reused
	private static final Scanner input = new Scanner(System.in);
	
	public static void main(String[] args) {
	
	String choice="";
	do { MainMenu();
		
		choice = input.next().trim().toUpperCase();
		switch(choice) {
		case "A":
			DisplayMenu(); 
			break;
		case "B":
			AddProduct(); 
			break; 
		case "C":
			RemoveProduct(); break;
		case "D":
			CheckProduct(); break;
		case "E":
			System.exit(0);
		default:
		System.out.println("Invalid choice");
		}
		}while(!choice.equals("E"));
		System.out.println("Exiting ....");
		input.close();
}

	private static void MainMenu() {
		System.out.println("===== Tools Inventory ===== ");
		System.out.println("A - Display all products");
		System.out.println("B - Add products");
		System.out.println("C - Remove Products");
		System.out.println("D - Check Products");
		System.out.println("E - Exit");
		System.out.print("Enter your choice: ");
	}


	private static void DisplayMenu() {

		System.out.println("\nAll products:");
        if (tools.isEmpty()) {
            System.out.println("(No products in inventory.)");
            return;
        }
			for (int i = 0; i < tools.size(); i++) {
            System.out.println(tools.get(i));
        }
	
	}
	
	private static void AddProduct() {
		
		System.out.print("Enter a product: ");
		input.nextLine();
		String product=input.nextLine().trim();	
		

		if (product.isEmpty()) {
            System.out.println("Product name cannot be empty.");
            return;
        }
		

		tools.add(product);
        System.out.println("Product successfully added: " + product);
		
	}
	
	private static void RemoveProduct() {

		if (tools.isEmpty()) {
            System.out.println("\nInventory is empty. Nothing to remove.");
            return;
        }
		
		System.out.print("Enter a product to remove: ");
		input.nextLine();
		String product=input.nextLine().trim();	
		
		boolean removed = tools.remove(product); 
		System.out.println( product + " product removed " );

	}
	
	private static void CheckProduct() {
		
		if (tools.isEmpty()) {
            System.out.println("\nInventory is empty. Nothing to check.");
            return;
        }
		

		System.out.print("Enter product name to check: ");
		input.nextLine();
		String name = input.nextLine().trim();

		boolean found = tools.contains(name);
//		boolean found = tools.stream().anyMatch(tool -> tool.equalsIgnoreCase(name));

		if (found) {
        System.out.println(name + " is available in inventory.");
		} 	else {
        System.out.println(name + " is NOT available.");
    }

		
	}
}
