package Scanner;
import java.util.*; 

public class LargestOfThree {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter three numbers: ");
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		int num3 = sc.nextInt();
		if(num1 > num2 && num1 > num3) {
			System.out.println(num1);
		}else if(num2 > num1 && num2 > num3) {
			System.out.println(num2);
		}else {
			System.out.println(num3);
		}
		sc.close();
	}

}
