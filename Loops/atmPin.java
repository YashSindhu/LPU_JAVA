package Loops;
import java.util.*;

public class atmPin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int correctPin = 1234;
		int enteredPin;
		do {
            System.out.print("Enter PIN: ");
            enteredPin = sc.nextInt();
            if(enteredPin != correctPin) {
                System.out.println("Wrong PIN! Try again.");
            }
        } while(enteredPin != correctPin);
        System.out.println("PIN accepted!");
        sc.close();
	}

}
