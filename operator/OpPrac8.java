package operator;

public class OpPrac8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int price = 5000;
		boolean premMem = false;
		boolean discount = (price > 3000 && premMem ? true : false);
		double discPrice = 0.2 * price;
		System.out.println("Final amount to pay = " + discPrice);
		System.out.println(discount ? "Discount Applied" : "not applied");
	}

}
