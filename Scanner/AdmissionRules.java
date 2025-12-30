package Scanner;
import java.util.*;

public class AdmissionRules {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter marks: ");
	        int marks = sc.nextInt();
	        System.out.print("Sports quota (true/false): ");
	        boolean sports = sc.nextBoolean();

	        if (marks >= 90 && sports) {
	            System.out.println("Tier-1 Seat");
	        } else if (marks >= 90) {
	            System.out.println("Tier-2 Seat");
	        } else if (marks >= 75) {
	            System.out.println("Tier-3 Seat");
	        } else {
	            System.out.println("Rejected");
	        }
	        sc.close();
	}

}
