package operator;

public class OpPrac13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age = 11;
		double price = 250;
		boolean dis = age < 12 || age > 60 ;
		double disPrice = dis ? price * 0.3 : 0;
		System.out.println(disPrice);
		System.out.println(price - disPrice);

	}

}
