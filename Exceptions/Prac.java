package Exceptions;
import java.util.*;


public class Prac {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();
		while (true) {
            try {
                System.out.print("Enter a number greater than 0: ");
                num = sc.nextInt();

                if (num > 0) {
                    System.out.println("Valid number entered: " + num);
                    break;   // exit loop when valid
                } else {
                    System.out.println("Number must be greater than 0. Try again.");
                }

            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.next(); // clears wrong input (like string)
            }
        }
		sc.close();
	}
}
