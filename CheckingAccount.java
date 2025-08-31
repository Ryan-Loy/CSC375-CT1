
public class CheckingAccount extends BankAccount{
	double interestRate;

	public CheckingAccount (String firstName, String lastName, int accountID, double interestRate) {
		super (firstName, lastName, accountID);
		this.interestRate = interestRate;
	}
	
	public void processWithdrawal(double value) {
		if (value <= getBalance()) {
			withdrawal(value);
		} else {
			double newBalance = getBalance() - value - 30;
			System.out.println("Overdraft withdrawal of $" + value + " successfully processed.");
			System.out.println("Overdraft fee of $30 has been added.");
			
			try {
				java.lang.reflect.Field balanceField = BankAccount.class.getDeclaredField("balance");
				balanceField.setAccessible(true);
				balanceField.set(this,  newBalance);
			} catch (Exception e) {
				System.out.println("Error occured while processing the overdraft.");
			}
		}
	}
	
	public void displayAccount() {
		accountSummary();
		System.out.println("Interest Rate: " + interestRate + "%");
	}
}
