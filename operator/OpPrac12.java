package operator;

public class OpPrac12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int weight = 500;
		int score = 9;
		boolean status = (weight > 450 && weight < 550) && score >= 8;
		System.out.println(status ? "Accepted" : "Rejected");

	}

}
