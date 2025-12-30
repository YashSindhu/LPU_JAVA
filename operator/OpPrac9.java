package operator;

public class OpPrac9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age = 38;
		int salary = 30000;
		int creditScore = 760;
		String check = ((age >21 && age < 60) && salary >= 25000 && creditScore >= 700? "Eligible"
		: "Not eligible");
		System.out.println(check);
		
	}

}
