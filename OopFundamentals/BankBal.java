package OopFundamentals;

public class BankBal {
	private int balance;
	public void setDeposit(int amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Invalid deposit amount");
        }
    }
	int getDeposit() {
		return balance;
	}
}
