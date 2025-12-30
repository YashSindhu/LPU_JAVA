package Scanner;
import java.util.Scanner;

public class ScnnerPrac1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the input: ");
		String inp = sc.nextLine();
		switch(inp){
			case "Mon":
				System.out.println("Eat Dosa");
				break;
			case "Tue":
				System.out.println("Eat Parantha");
				break;
			case "Wed":
				System.out.println("Eat Churma");
				break;
			case "Thr":
				System.out.println("Eat Roti-Sabji");
				break;
			case "Fri":
				System.out.println("Eat Bajre ki khichdi");
				break;
			case "Sat":
				System.out.println("Eat Dalia");
				break;
			case "Sun":
				System.out.println("Eat Parantha");
				break;
			default :{
				System.out.println("Enter correct input");
			}
		}
		
		sc.close();

	}

}
