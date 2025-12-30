package Loops;
import java.util.*;

public class TotalMarks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int total = 0;
        for(int i = 1; i <= 5; i++) {
            System.out.print("Enter marks for student " + i + ": ");
            total += sc.nextInt();
        }
        System.out.println("Total marks: " + total);
        sc.close();
	}

}
