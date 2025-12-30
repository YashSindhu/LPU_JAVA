package operator;

public class OpPrac {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int accountBal = 5000;
		String status = "Active";
		int withdrawalAmt = 1000;
		System.out.println(accountBal > 0 && status == "Active" ? "Allow withdrawal and remaining balance is = " + (accountBal -= withdrawalAmt) : "Access Denied");

	}

}
