package Scanner;
import java.util.*;

public class Calculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number: ");
		int num1 = sc.nextInt();
		System.out.println("Enter second number: ");
		int num2 = sc.nextInt();
		
		System.out.println("Select Action:- ");
		System.out.println("1. Add");
		System.out.println("2. Subtract");
		System.out.println("3. Multiply");
		System.out.println("4. Divide");
		int choice = sc.nextInt();
		
		switch(choice) {
			case	 1:
				System.out.println("Result = "+(num1 +num2));
				break;
			case 2:
				System.out.println("Result = "+(num1-num2));
				break;
			case 3:
				System.out.println("Result = "+(num1 * num2));
				break;
			case 4:
				if(num2 != 0) {
					System.out.println("Result = "+(num1/num2));
					break;
				}else {
					System.out.println("Cann't divide by Zero");
				}
			default:
				System.out.println("Enter a valid input");
			
		}
		
		
		sc.close();

	}

}
