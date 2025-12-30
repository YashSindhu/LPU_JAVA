package Scanner;
import java.util.*;

public class HikeRules {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter rating: ");
        int rating = sc.nextInt();

        if (rating == 5) {
            System.out.println("30% Hike");
        } else if (rating == 4) {
            System.out.println("20% Hike");
        } else if (rating == 3) {
            System.out.println("10% Hike");
        } else if (rating >= 0 && rating < 3) {
            System.out.println("No Hike");
        } else {
            System.out.println("Invalid Rating");
        }
        sc.close();
	}

}
