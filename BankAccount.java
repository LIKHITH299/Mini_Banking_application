
public class BankAccount {
	private int accountNumber;
	private String accountHolderName;
	private int pin;
	private double balance;
	
	BankAccount(int accountNumber, String accountHolderName, int pin, double balance){
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.pin = pin;
		this.balance = balance;
	}
	
	public boolean login(int enteredPin) {
		if(enteredPin == pin) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public void checkBalance() {
		System.out.println("Current Balance: " + balance);
	}
	
	public void deposit(double amount) {
		if(amount>0) {
			balance+=amount;
		}
		else {
			System.out.println("Invalid Deposit Amount.");
		}
	}
	
	public void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance = balance-amount;
		}
		else if(amount>balance) {
			System.out.println("Insufficient Balance.");
		}
		else {
			System.out.println("Invalid Withdrawal Amount.");
		}
	}
	
	public void displayAccountDetails() {
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Account Holder Name: " + accountHolderName);
	}
}
