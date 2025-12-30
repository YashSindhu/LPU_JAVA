package operator;

public class OpPrac18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age = 26;
        boolean smoking = false;
        boolean drinking = false;
        int healthScore = 9;

        boolean eligible = (age >= 25 && !smoking && !drinking && healthScore >= 8);

        System.out.println(eligible ? "Premium Applicable" : "Premium Not Applicable");
	}

}
