package Scanner;
import java.util.*;
public class Role {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter role (Admin/Manager/User): ");
        String role = sc.next();

        if (role.equalsIgnoreCase("Admin")
                || role.equalsIgnoreCase("Manager")
                || role.equalsIgnoreCase("User")) {

            System.out.print("Enter password: ");
            String pass = sc.next();

            if (pass.equals("1234")) {
                System.out.println("Login Successful");
            } else {
                System.out.println("Wrong Password");
            }
        } else {
            System.out.println("Invalid Role");
        }
        sc.close();
	}

}
