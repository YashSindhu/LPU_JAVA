package Scanner;
import java.util.*;

public class VowelOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a character: ");
		char ch = sc.next().charAt(0);
		if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
			System.out.println("It's a vowel");
		}else {
			System.out.println("Not vowel");
		}
		sc.close();
	}

}
