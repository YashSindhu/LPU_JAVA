package Scanner;
import java.util.*;

public class FoodItem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.println("Menu:");
        System.out.println("1. Burger");
        System.out.println("2. Pizza");
        System.out.println("3. Pasta");
        System.out.println("4. Coffee");

        System.out.print("Enter item number: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Burger - ₹120");
                break;
            case 2:
                System.out.println("Pizza - ₹250");
                break;
            case 3:
                System.out.println("Pasta - ₹180");
                break;
            case 4:
                System.out.println("Coffee - ₹80");
                break;
            default:
                System.out.println("Invalid menu choice");
        }
        sc.close();
	}

}
