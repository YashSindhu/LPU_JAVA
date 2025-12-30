package Loops;
import java.util.*;
public class gameMenu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String choice;
        do {
            System.out.println("1. Start Game");
            System.out.println("2. Settings");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            choice = sc.next();
            
            if(choice.equals("1")) {
                System.out.println("Game started!");
            } else if(choice.equals("2")) {
                System.out.println("Settings opened!");
            }
        } while(!choice.equals("3"));
        System.out.println("Game exited!");
        sc.close();

	}

}
