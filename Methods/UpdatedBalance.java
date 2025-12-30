package Methods;
import java.util.*;

public class UpdatedBalance {
	public static int updateBal(int bal, int add) {
		return bal+add;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int bal = 50000;
		System.out.println("Deposite amt: ");
		int add = sc.nextInt();
		int res = updateBal(bal,add);
		System.out.println("Updated bal: "+res);
		
		sc.close();
		
	}

}
