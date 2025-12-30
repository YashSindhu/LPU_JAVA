package operator;

public class OpPrac1 {
	public static void main(String args[]) {
		int rating = 5;
		int exp = 4;
		int salary = 5000;
		String Action = "No";
		boolean res = ((rating > 4 && Action == "No") || (exp > 5 && Action == "No") ? true:false);
		System.out.println(res ? salary += 1000 : "Not Eligible" );
	}
}
