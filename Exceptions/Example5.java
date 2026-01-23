package Exceptions;

public class Example5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Hiiiii......");
		try {
			System.out.println("hiiiii...");
			try {
				System.out.println(10/0);
			}
			
			catch(ArithmeticException e) {
				System.out.println("Handled...");
			}
			
			catch(NullPointerException n) {
				System.out.println("Handled in 2nd catch..");
			}finally {
				System.out.println("From inner finally");
			}
		}finally {
			System.out.println("From outer finally....");
		}
		System.out.println("Byeee...");

	}

}
