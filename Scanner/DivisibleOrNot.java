package Scanner;
import java.util.*;

public class DivisibleOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();
		if(num % 5 == 0 && num %3 == 0) {
			System.out.println("Divisible by both");
		}else {
			System.out.println("Not");
		}
		sc.close();
	}

}
