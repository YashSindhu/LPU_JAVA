package operator;

public class OpPrac2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double amt = 2200;
		boolean premiumUser = false;
		boolean firstTime = false;
		
		boolean discount = ((amt > 2000 && premiumUser) || (amt > 2000 && !firstTime) ? true : false);
		amt -= discount ? 500 : 0;
		System.out.println("Final amount = " + amt);
	}

}
