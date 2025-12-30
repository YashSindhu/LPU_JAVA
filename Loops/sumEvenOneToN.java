package Loops;
import java.util.*;

public class sumEvenOneToN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter N: ");
        int n = sc.nextInt();
        int sum = 0;
        for(int i = 2; i <= n; i += 2) {
            sum += i;
        }
        System.out.println("Sum of even numbers from 1 to " + n + ": " + sum);
        sc.close();
	}

}
