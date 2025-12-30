package operator;

public class OpPrac4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean correct = false;
		boolean locked  = false;
		int attempt = 3;
		
		attempt += !correct ? 1 : 0;
		locked = attempt > 3 ? true : false;
		
		System.out.println(locked ? "Locked" : "Try again");
			

	}

}
