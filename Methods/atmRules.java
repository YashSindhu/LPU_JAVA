package Methods;
import java.util.*;

public class atmRules {
	
	public static int remBal(int bal, int withdraw) {
		if(withdraw > bal) {
			System.out.println("Insufficient balance.");
			return bal;
		}
		return bal-withdraw;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int bal = 50000;
		System.out.println("Enter am: ");
		int amt = sc.nextInt();
		System.out.println("Remaning bal: "+remBal(bal,amt));
		
		sc.close();
	}

}
