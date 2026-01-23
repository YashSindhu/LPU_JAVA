package NonPrimitiveTypeCasting;
import java.util.*;
public class Uber {
	void rideType() {
        System.out.println("Generic Uber ride");
    }
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Select type of car: ");
		System.out.println("1. Mini");
		System.out.println("2. Sedan");
		System.out.println("3. Luxary");
		System.out.print("Enter your choice: ");
		int choice = sc.nextInt();
		Uber ride = null;
		switch(choice) {
			case 1:
				ride = new Mini();
				break;
			case 2:
				ride = new Sedan();
				break;
			case 3:
				ride = new Luxary();
				break;
			default:
				System.out.println("Invalid choice");
				return;
		}
		ride.rideType();
		
				
	}
	
	
}
