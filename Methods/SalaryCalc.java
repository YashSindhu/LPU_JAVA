package Methods;
import java.util.*;

public class SalaryCalc {

	public static double salary(double basic) {
        return basic;
    }

    public static double salary(double basic, double bonus) {
        return basic + bonus;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("1. Basic Salary Only\n2. Basic + Bonus\nEnter choice: ");
        int choice = sc.nextInt();
        double total = 0;

        if (choice == 1) {
            System.out.print("Enter basic salary: ");
            double basic = sc.nextDouble();
            total = salary(basic);

        } else if (choice == 2) {
            System.out.print("Enter basic salary: ");
            double basic = sc.nextDouble();
            System.out.print("Enter bonus amount: ");
            double bonus = sc.nextDouble();
            total = salary(basic, bonus);

        } else {
            System.out.println("Invalid choice");
            sc.close();
            return;
        }

        System.out.println("Total Salary: ₹" + total);
        sc.close();
    }

}
