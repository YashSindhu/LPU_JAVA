package Methods;
import java.util.*;

public class Result {
	public static int total(int a, int b, int c) {
		return a + b + c;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num1: ");
		int num1 = sc.nextInt();
		System.out.println("Enter num2: ");
		int num2 = sc.nextInt();
		System.out.println("Enter num3 ");
		int num3 = sc.nextInt();
		
		int res = total(num1, num2, num3);
		System.out.println("Result is: " + res);
		
		sc.close();
	}

}
