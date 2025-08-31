
public class test {
	public static void main(String[] args) {
		CheckingAccount testAccount = new CheckingAccount("Ryan", "Loy", 1, 4);
		
		testAccount.displayAccount();
		testAccount.deposit(2000);
		testAccount.processWithdrawal(500);
		testAccount.processWithdrawal(1501);
		testAccount.displayAccount();
	}
}
