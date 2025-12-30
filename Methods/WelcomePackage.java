package Methods;
import java.util.*;

public class WelcomePackage {
	public static void displayMessage() {
		System.out.println("Welcome, you logged in!!");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		boolean login = true;
		if(login) {
			displayMessage();
		}
		
		
		sc.close();
	}

}
