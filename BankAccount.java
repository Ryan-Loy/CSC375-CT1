
public class BankAccount {
	String firstName;
	String lastName;
	int accountID;
	double balance;
	
	public BankAccount(String firstName, String lastName, int accountID) {
		this.firstName= firstName;
		this.lastName = lastName;
		this.accountID = accountID;
		this.balance = 0.0;
	}
	
	public void deposit(double value) {
		if (value > 0) {
			balance += value;
			System.out.println("Successfully deposited $" + value);
		} else {
			System.out.println("Please enter a valid positive number for the deposit value.");
		}
	}
	
	public void withdrawal (double value) {
		if ((value > 0) && (value <= balance)) {
			balance -= value;
			System.out.println("Successfully withdrew $" + value);
		} else {
			System.out.println("Error. Invalid input or insufficient funds in the account");
		}
	}
	
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public int getAccountID () {
		return accountID;
	}
	public void setAccountID(int accountID) {
		this.accountID = accountID;
	}
	public double getBalance() {
		return balance;
	}
	
	public void accountSummary() {
		System.out.println("Account Summary:");
		System.out.println("Name: " + firstName + " " + lastName);
		System.out.println("Account ID: " + accountID);
		System.out.println("Balance: $" + balance);
	}
}
