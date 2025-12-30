package operator;

public class OperactoPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks = 76;
		int attandance = 80;
		String res = (marks > 40 && attandance > 75 ? "Pass and marks = " + (marks += 5) : "Fail");
		System.out.println(res);
		
	}

}
