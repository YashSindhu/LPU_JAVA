package operator;

public class OpPrac10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double limit = 2.0;
		double dataUsage = 1.5;
		double percentage = (dataUsage / limit ) * 100;
		
		boolean alert = percentage >= 90.0 ;
		System.out.println("Alert status - " + (alert ? "Alert!!" : "No alert"));
		System.out.println(percentage);

	}

}
