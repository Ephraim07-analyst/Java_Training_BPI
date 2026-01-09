package Module4_Seatwork1;

public class BankAccount {
	
	private static String getAccountName(String accountNumber) {
		if ("ACC-001".equals(accountNumber)) {
			return "Juan Dela Cruz";
		}else if ("ACC-002".equals(accountNumber)) {
			return "Maria Santos";
			
		}else {
			return null;
		}
		
	}
	
	public static void testCase(String accountNumber) {
		 System.out.println();
	     System.out.println("Looking up account: " + accountNumber);
		try {
			String name = getAccountName(accountNumber);
			String upper = name.toUpperCase();
			System.out.println("Account holder: " + upper);
			
		}catch (NullPointerException e){
			System.out.println("Error: Account not found");
			
		}
		
	}

}
