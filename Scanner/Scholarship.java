package Scanner;
import java.util.*;

public class Scholarship {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter marks: ");
		int marks = sc.nextInt();
		System.out.println("Family income: ");
		int familyIncome = sc.nextInt();
		
		if(marks >= 85 && familyIncome <= 300000) {
			System.out.println("Scholarship Allowed");
		}else {
			System.out.println("Not allowed");
		}
		sc.close();

	}

}
