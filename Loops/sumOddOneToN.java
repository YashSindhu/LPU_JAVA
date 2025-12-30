package Loops;
import java.util.*;

public class sumOddOneToN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int num = sc.nextInt();
		int sum = 0;
		for(int i = 1; i<= num; i++) {
			if(i%2 != 0) {
				sum += i;
			}
		}
		System.out.println("Sum of odd numbers from 1 to "+num+": "+sum);
		sc.close();
	}

}
