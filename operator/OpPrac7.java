package operator;

public class OpPrac7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sub1 = 60;
		int sub2 = 49;
		int sub3 = 76;
		int totalMarks = sub1+sub2+sub3;
		boolean pass = (sub1 >= 40 && sub2 >= 40 && sub3 >= 40 ? true : false);
		System.out.println(pass? "You are pass and total marks are: " + totalMarks : "You are fail and total marks are: " + totalMarks);
	}

}
