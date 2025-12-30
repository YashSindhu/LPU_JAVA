package Scanner;
import java.util.*;

public class ATM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter balance: ");
		int balance = sc.nextInt();
		System.out.println("Enter amount: ");
		int amount = sc.nextInt();
		if(balance >= amount && amount % 100 == 0) {
			System.out.println("Allowed");
		}else {
			System.out.println("Not allowed");
		}
		sc.close();
	}

}
