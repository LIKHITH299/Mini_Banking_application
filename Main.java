import java.util.*;
public class Main {

	public static void main(String[] args) {
		BankAccount account = new BankAccount(1001, "Rahul", 1234, 5000.0);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter PIN:");
		int pin = sc.nextInt();
		
		if(account.login(pin)) {
			System.out.println("Login Successful");
		}
		else {
			System.out.println("Invalid PIN");
		}
		
		System.out.println("1. Check Balance\r\n"
				+ "2. Deposit Amount\r\n"
				+ "3. Withdraw Amount\r\n"
				+ "4. Display Account Details\r\n"
				+ "5. Exit");
		
		System.out.println("Enter your choice:");
		int choice = sc.nextInt();
		switch(choice) {
		case 1:  account.checkBalance();
		break;
		
		case 2:System.out.println("Enter deposit amount:");
		double amt = sc.nextDouble();
		account.deposit(amt);
			System.out.println("Amount Deposited Successfully");
		account.checkBalance();
		break;
		
		case 3: System.out.println("Enter withdrawal amount: ");
		double with = sc.nextDouble();
		account.withdraw(with);
		System.out.println("Amount Withdrawn Successfully");
		account.checkBalance();
		break;
		
		case 4: account.displayAccountDetails();
		break;
		
		case 5: System.out.println("Thank you for using the Bank Application");
			return;
		}
	}
}

