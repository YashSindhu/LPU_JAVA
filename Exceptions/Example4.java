package Exceptions;

public class Example4 {
	public static void main(String[] args) {
		try {
			int a =10;
			int b = 5;
			int res = a/b;
			System.out.println(res);
		}finally {
			System.out.println("From Finally...");
		}
	}
}
