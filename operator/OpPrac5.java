package operator;

public class OpPrac5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int unitsConsumed = 400;
		boolean comercialCustomer = false;
		int bill = 0;
		bill = (unitsConsumed > 300 || comercialCustomer ? unitsConsumed * 6 : unitsConsumed * 4);
		bill += bill * 0.1;
		
		System.out.println("Total bill: "+bill);

	}

}
