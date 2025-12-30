package Scanner;
import java.util.*;

public class CheckBetween {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();
		if(num > 10 && num < 20) {
			System.out.println("Yes");
		}else {
			System.out.println("No");
		}
		sc.close();

	}

}
