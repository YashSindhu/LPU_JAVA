package OopFundamentals;

public class Bank {
    private double balance;
    
    public Bank(double balance) {
        this.balance = balance;
    }
    
    public boolean withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= 15000) {
            balance -= amount;
            return true;
        }
        return false;
    }
    
    public double getBalance() {
        return balance;
    }
}