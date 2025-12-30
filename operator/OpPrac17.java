package operator;

public class OpPrac17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int speed = 50;
		boolean seatbelt = true;
		boolean fine = (speed > 60 && !seatbelt);
		System.out.println(fine ? "Fine" : "No fine");

	}

}
