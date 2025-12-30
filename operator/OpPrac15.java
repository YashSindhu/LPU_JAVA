package operator;

public class OpPrac15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks = 90;
		int familyIncome = 250000;
		boolean sportsQuota = true;
		boolean ncc = true;
		boolean eligible = (marks >= 85) && (familyIncome < 300000) && (sportsQuota || ncc);
		System.out.println(eligible);

	}

}
