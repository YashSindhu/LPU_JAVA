package Methods;
import java.util.*;

public class MethodPrac {
	
	public static int add(int num1, int num2) {
		return num1+num2;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num1: ");
		int num1 = sc.nextInt();
		System.out.println("Enter num2: ");
		int num2 = sc.nextInt();
		System.out.println("Sum of "+num1+" + "+num2+" = "+add(num1,num2));
		
		sc.close();
	}

}
