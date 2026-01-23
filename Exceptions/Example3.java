package Exceptions;

public class Example3 {
	public static void main(String[] args) {
		System.out.println("Hiee...");
		try {
			System.out.println(10/0);
		}
		catch(ArithmeticException e) {
			System.out.println("handled....");
		}
		catch(NullPointerException n) {
			System.out.println("Handled.....");
		}finally {
			System.out.println("From finally....");
		}
		System.out.println("Byee....");
	}
}
