package Module4_Seatwork1;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Bank Account Name Display ===");

        // Test valid account
        BankAccount.testCase("ACC-001");

        // Test invalid account (will trigger NullPointerException and be caught)
        BankAccount.testCase("ACC-999");

        System.out.println();
        System.out.println("=== Program completed successfully! ===");
    }
}
