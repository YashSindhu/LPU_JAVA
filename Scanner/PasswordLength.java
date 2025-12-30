package Scanner;
import java.util.*;

public class PasswordLength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter password: ");
		String pass = sc.nextLine();
		
		if(pass.length() < 6) {
			System.out.println("Weak password!!");
		}else if(pass.length()>= 6 && pass.length() < 10) {
			System.out.println("Medium");
		}else if(pass.length() >= 10) {
			System.out.println("Strong");
		}
		
		sc.close();
	}

}
