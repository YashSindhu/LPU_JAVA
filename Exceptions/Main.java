package Exceptions;

public class Main {
	public static void main(String[] args) {
		BankAccount account = new BankAccount(5000);
		try {
			account.withdraw(1200);
		}catch(InsufficientBalanceException e) {
			System.out.println(e.getMessage());
		}
	}
}
