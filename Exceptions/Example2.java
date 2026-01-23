package Exceptions;
//import java.util.*;

public class Example2 {
	public static void main(String[] args) {
		try {
			System.out.println(10/0);
		}catch(NullPointerException n) {
			System.out.println("Handled in catch1-1");
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Handled in catch-2");
		}catch(Exception n) { // Parent should be at last if multiple catches are there
			System.out.println("Handled in Parent");
		}
		System.out.println("byee...");
	}
}
