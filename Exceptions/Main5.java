package Exceptions;

class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String msg) {
        super(msg);
    }
}

class InvalidPinException extends Exception {
    InvalidPinException(String msg) {
        super(msg);
    }
}

class ATMOutOfCashException extends Exception {
    ATMOutOfCashException(String msg) {
        super(msg);
    }
}

class ATM {

    int atmCash;
    int userBalance;
    int correctPin = 1234;

    ATM(int atmCash, int userBalance) {
        this.atmCash = atmCash;
        this.userBalance = userBalance;
    }

    void withdraw(int pin, int amount)
            throws InvalidPinException, InsufficientBalanceException, ATMOutOfCashException {

        if (pin != correctPin) {
            throw new InvalidPinException("Invalid PIN");
        }

        if (amount > userBalance) {
            throw new InsufficientBalanceException("Insufficient balance in account");
        }

        if (amount > atmCash) {
            throw new ATMOutOfCashException("ATM is out of cash");
        }

        userBalance -= amount;
        atmCash -= amount;

        System.out.println("Withdrawal successful");
        System.out.println("Remaining account balance: " + userBalance);
    }
}

public class Main5 {
	 public static void main(String[] args) {

	        ATM atm = new ATM(10000, 5000);

	        try {
	            atm.withdraw(1234, 4000); 
	        } catch (InvalidPinException e) {
	            System.out.println(e.getMessage());
	        } 
	        catch (InsufficientBalanceException e) {
	            System.out.println(e.getMessage());
	        } 
	        catch (ATMOutOfCashException e) {
	            System.out.println(e.getMessage());
	        }
	    }
}
