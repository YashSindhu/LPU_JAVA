package Methods;
import java.util.*;

public class Attandance {
	
	public static void attandance(String s) {
		System.out.println(s+" is present");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter name: ");
		String s = sc.next();
		attandance(s);
		
		sc.close();
	}

}
