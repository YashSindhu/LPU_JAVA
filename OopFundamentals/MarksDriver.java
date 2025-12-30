package OopFundamentals;
import java.util.*;

public class MarksDriver {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Marks m1 = new Marks();
		System.out.println("Enter marks: ");
		int marks = sc.nextInt();
		m1.setMarks(marks);
		System.out.println("Marks are: "+m1.getMarks());
	}
}
