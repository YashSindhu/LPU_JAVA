package operator;

public class OpPrac16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int totalBill = 3300;
		int numberOfPeople = 3;
		double gst = 0.18 * totalBill;
		double finalBill = totalBill + gst;
		double billPerPerson = finalBill / numberOfPeople;
		System.out.println("GST is: " + gst);
		System.out.println("Bill per person is: " + billPerPerson);
		
		

	}

}
