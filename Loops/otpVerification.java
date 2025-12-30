package Loops;
import java.util.*;

public class otpVerification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int correctOtp = 1234;
        int attempts = 0;
        int enteredOtp;
        
        do {
            System.out.print("Enter OTP: ");
            enteredOtp = sc.nextInt();
            attempts++;
            
            if(enteredOtp != correctOtp) {
                System.out.println("Wrong OTP! Attempts left: " + (3 - attempts));
            }
        } while(enteredOtp != correctOtp && attempts < 3);
        
        if(enteredOtp == correctOtp) {
            System.out.println("OTP verified!");
        } else {
            System.out.println("Maximum attempts reached!");
        }
        
        sc.close();
        
	}

}
