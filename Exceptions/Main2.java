package Exceptions;

class TemperatureOutOfRangeException extends Exception{
	TemperatureOutOfRangeException(String msg){
		super(msg);
	}
}

class TemperatureSensor{
	 void readTemperature(int temp) throws TemperatureOutOfRangeException {

	        if (temp < -50 || temp > 100) {
	            throw new TemperatureOutOfRangeException(
	                "Temperature out of range: " + temp
	            );
	        }

	        System.out.println("Temperature is normal: " + temp + "°C");
	    }
}

public class Main2 {
	public static void main(String[] args) {
		TemperatureSensor sensor = new TemperatureSensor();

        try {
            sensor.readTemperature(50);
        } catch (TemperatureOutOfRangeException e) {
            System.out.println(e.getMessage());
        }
	}
}
