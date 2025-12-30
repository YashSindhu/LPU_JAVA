package Loops;
import java.util.*;

public class atmMenu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String choice;
		do {
			System.out.println("1. Add Money");
			System.out.println("2. Withdraw");
			System.out.println("3. Logout");
            System.out.print("Choose option: ");
            choice = sc.next();
            
            if(choice.equals("1")) {
                System.out.println("Balance: $1000");
            } else if(choice.equals("2")) {
                System.out.println("Withdrawal successful!");
            }
        } while(!choice.equals("3"));
        System.out.println("Logged out!");
        sc.close();
		
	}

}
