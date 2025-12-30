package Scanner;
import java.util.*;

public class PosNeg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a  number: ");
		int num = sc.nextInt();
		if(num < 0) {
			System.out.println("Negative");
		}else {
			System.out.println("Positive");
		}
		
		sc.close();
	}

}
