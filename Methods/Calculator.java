package Methods;
import java.util.*;

public class Calculator {
	
	public static int add(int a, int b) {
		return a+b;
	}
	public static int add(int a, int b, int c) {
		return a + b + c;
	}
	public static double add(double a, double b) {
		return a+b;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println(add(5, 10));
        System.out.println(add(3, 4, 5));
        System.out.println(add(2.5, 3.7));
        sc.close();
	}

}
