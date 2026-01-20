
package activity9;

import activity9.exception.*;
import activity9.service.BankAccountService;

public class App {

    public static void main(String[] args) {
        BankAccountService service = new BankAccountService();

        System.out.println("=========================================");
        System.out.println("BANK ACCOUNT SERVICE - TEST SCENARIOS");
        System.out.println("=========================================");

        // --- Test Case 1 ---
        System.out.println("--- Test Case 1 ---");
        System.out.println("Description: Create account ACC001 with initial balance 10000");
        try {
            service.createAccount("ACC001", "John Doe", 10000);
            System.out.println("Result: SUCCESS");
        } catch (Exception e) {
            System.out.println("Result: EXCEPTION - " + e.getMessage());
        }
        System.out.println();

        // --- Test Case 2 ---
        System.out.println("--- Test Case 2 ---");
        System.out.println("Description: Create account ACC002 with initial balance 5000");
        try {
            service.createAccount("ACC002", "Jane Smith", 5000);
            System.out.println("Result: SUCCESS");
        } catch (Exception e) {
            System.out.println("Result: EXCEPTION - " + e.getMessage());
        }
        System.out.println();

        // --- Test Case 3 ---
        System.out.println("--- Test Case 3 ---");
        System.out.println("Description: Transfer 3000 from ACC001 to ACC002");
        try {
            service.transfer("ACC001", "ACC002", 3000);
            System.out.println("Result: SUCCESS");
        } catch (Exception e) {
            System.out.println("Result: EXCEPTION - " + e.getMessage());
        }
        System.out.println();

        // --- Test Case 4 ---
        System.out.println("--- Test Case 4 ---");
        System.out.println("Description: Transfer to non-existent account ACC999");
        try {
            service.transfer("ACC001", "ACC999", 1000);
            System.out.println("Result: SUCCESS");
        } catch (Exception e) {
            System.out.println("Result: EXCEPTION - " + e.getMessage());
        }
        System.out.println();

        // --- Test Case 5 ---
        System.out.println("--- Test Case 5 ---");
        System.out.println("Description: Transfer with negative amount");
        try {
            service.transfer("ACC001", "ACC002", -500);
            System.out.println("Result: SUCCESS");
        } catch (Exception e) {
            System.out.println("Result: EXCEPTION - " + e.getMessage());
        }
        System.out.println();

        // --- Test Case 6 ---
        System.out.println("--- Test Case 6 ---");
        System.out.println("Description: Transfer to same account");
        try {
            service.transfer("ACC001", "ACC001", 1000);
            System.out.println("Result: SUCCESS");
        } catch (Exception e) {
            System.out.println("Result: EXCEPTION - " + e.getMessage());
        }
        System.out.println();

        // --- Test Case 7 ---
        System.out.println("--- Test Case 7 ---");
        System.out.println("Description: Transfer from non-existent account");
        try {
            service.transfer("ACC999", "ACC002", 1000);
            System.out.println("Result: SUCCESS");
        } catch (Exception e) {
            System.out.println("Result: EXCEPTION - " + e.getMessage());
        }
        System.out.println();

        // --- Test Case 8 ---
        System.out.println("--- Test Case 8 ---");
        System.out.println("Description: Transfer with insufficient funds");
        try {
            service.transfer("ACC002", "ACC001", 50000);
            System.out.println("Result: SUCCESS");
        } catch (Exception e) {
            System.out.println("Result: EXCEPTION - " + e.getMessage());
        }
        System.out.println();

        // --- Test Case 9 ---
        System.out.println("--- Test Case 9 ---");
        System.out.println("Description: Create duplicate account ACC001");
        try {
            service.createAccount("ACC001", "Bob Johnson", 700);
            System.out.println("Result: SUCCESS");
        } catch (Exception e) {
            System.out.println("Result: EXCEPTION - " + e.getMessage());
        }
        System.out.println();

        // --- Test Case 10 ---
        System.out.println("--- Test Case 10 ---");
        System.out.println("Description: Create account with null account number");
        try {
            service.createAccount(null, "Alice Brown", 1000);
            System.out.println("Result: SUCCESS");
        } catch (Exception e) {
            System.out.println("Result: EXCEPTION - " + e.getMessage());
        }
        System.out.println();

        // --- Test Case 11 ---
        System.out.println("--- Test Case 11 ---");
        System.out.println("Description: Create account with empty owner name");
        try {
            service.createAccount("ACC010", "", 1500);
            System.out.println("Result: SUCCESS");
        } catch (Exception e) {
            System.out.println("Result: EXCEPTION - " + e.getMessage());
        }
        System.out.println();

        // --- Test Case 12 ---
        System.out.println("--- Test Case 12 ---");
        System.out.println("Description: Create account with negative balance");
        try {
            service.createAccount("ACC011", "Charlie Wilson", -1000);
            System.out.println("Result: SUCCESS");
        } catch (Exception e) {
            System.out.println("Result: EXCEPTION - " + e.getMessage());
        }
        System.out.println();

        System.out.println("=========================================");
        System.out.println("ALL TEST CASES COMPLETED!");
        System.out.println("Check your logs to see the results.");
        System.out.println("=========================================");
    }
}
