package Loops;


public class temperatureMachine {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int temp = 50;
        while(temp <= 100) {
            System.out.println("Temperature: " + temp + "°C - System running");
            temp += 10;
        }
        System.out.println("Temperature: " + temp + "°C - System stopped!");

	}

}
