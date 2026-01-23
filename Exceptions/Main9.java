package Exceptions;

class NetworkFailureException extends Exception {
    NetworkFailureException(String msg) {
        super(msg);
    }
}

class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String msg) {
        super(msg);
    }
}

class InvalidBeneficiaryException extends Exception {
    InvalidBeneficiaryException(String msg) {
        super(msg);
    }
}

class MoneyTransfer {

    boolean networkAvailable;
    boolean validBeneficiary;
    int balance;

    MoneyTransfer(boolean networkAvailable, boolean validBeneficiary, int balance) {
        this.networkAvailable = networkAvailable;
        this.validBeneficiary = validBeneficiary;
        this.balance = balance;
    }

    void transfer(int amount)
            throws NetworkFailureException,
                   InsufficientBalanceException,
                   InvalidBeneficiaryException {

        if (!networkAvailable) {
            throw new NetworkFailureException("Network failure occurred");
        }

        if (!validBeneficiary) {
            throw new InvalidBeneficiaryException("Invalid beneficiary account");
        }

        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        balance -= amount;
        System.out.println("Money transfer successful");
        System.out.println("Remaining balance: " + balance);
    }
}

public class Main9 {
	public static void main(String[] args) {

        MoneyTransfer mt = new MoneyTransfer(true, true, 5000);

        try {
            mt.transfer(3000); 
        } catch (NetworkFailureException e) {
            System.out.println(e.getMessage());
        } catch (InvalidBeneficiaryException e) {
            System.out.println(e.getMessage());
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}
