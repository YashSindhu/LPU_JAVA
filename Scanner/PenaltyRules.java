package Scanner;
import java.util.*;

public class PenaltyRules {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter speed: ");
		int speed = sc.nextInt();
		if(speed > 120) {
			System.out.println("Licence cancelled");
		}else if(speed >= 90) {
			System.out.println("Heavy fine");
		}else if(speed >= 60) {
			System.out.println("Normal fine");
		}else if(speed <= 60) {
			System.out.println("No fine");
		}
		
		sc.close();
	}

}
