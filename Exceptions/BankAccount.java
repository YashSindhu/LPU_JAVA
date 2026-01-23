package Exceptions;

public class BankAccount {
	int bal;
	BankAccount(int bal){
		this.bal = bal;
	}
	
	void withdraw(int amount) throws InsufficientBalanceException{
		if(amount > bal) {
			throw new InsufficientBalanceException("Insufficient balance");
		}
		bal = bal - amount;
        System.out.println("Withdrawal successful");
        System.out.println("Remaining balance: " + bal);
	}
	
}
