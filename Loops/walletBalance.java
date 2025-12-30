package Loops;
import java.util.*;

public class walletBalance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int balance = 1000;
        while(balance > 0) {
            System.out.println("Current balance: " + balance);
            System.out.print("Enter transaction amount: ");
            int amount = sc.nextInt();
            balance -= amount;
        }
        System.out.println("Wallet empty!");
        sc.close();
	}

}