package Loops;
import java.util.*;

public class positiveNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int num;
        do {
            System.out.print("Enter a positive number: ");
            num = sc.nextInt();
            if(num <= 0) {
                System.out.println("Please enter a positive number!");
            }
        } while(num <= 0);
        System.out.println("Thank you! You entered: " + num);
        sc.close();
	}

}
