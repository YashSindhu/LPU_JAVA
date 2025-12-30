package operator;

public class OpPrac11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double total = 30;
		double attended = 20;
		double percentage = (attended / total) *100;
		System.out.println(attended >= 25 ? "Eligible" : "Not Eligible");
		System.out.println("Your attandance is: "+percentage + "%");
	}

}
