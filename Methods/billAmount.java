package Methods;
import java.util.*;

public class billAmount {
	public static int bill(int prod) {
		return prod;
	}
	public static int bill(int prod1, int prod2) {
		return prod1+prod2;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Number of items: ");
		int item = sc.nextInt();
		int total = 0;
		if(item == 1) {
			System.out.println("Enter price of item: ");
			int item1 = sc.nextInt();
			total = bill(item1);
			
		}else if(item == 2) {
			System.out.println("Enter price of 1st item: ");
			int item1 = sc.nextInt();
			System.out.println("Enter price of 2nd item: ");
			int item2 = sc.nextInt();
			total = bill(item1, item2);
		}
		
		System.out.println("Total bill: "+ total);
		
		sc.close();

	}

}
