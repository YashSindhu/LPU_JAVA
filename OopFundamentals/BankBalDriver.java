package OopFundamentals;

public class BankBalDriver {
	public static void main(String[] args) {
		BankBal b = new BankBal();
		b.setDeposit(100);
		b.setDeposit(1000);
		System.out.println("Balance: " + b.getDeposit());
	}
}
